package dev.akshay.dsService.services;

import dev.akshay.dsService.dto.ExpenseInfoDto;
import dev.akshay.dsService.entity.Expense;
import dev.akshay.dsService.model.DsRequest;
import dev.akshay.dsService.producer.ExpenseInfoEvent;
import dev.akshay.dsService.producer.ExpenseInfoProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DsService {

    @Autowired
    private ChatService chatService;

    @Autowired
    private  ExpenseInfoProducer expenseInfoProducer;


    public ResponseEntity<?> processRequest(DsRequest request) {

        boolean result = this.isBankMessage(request.getMessage());
        if (!result) {
            return ResponseEntity.ok("Not a valid bank transaction message");
        }



        ExpenseInfoDto expenseInfoDto =  chatService.processMessage(request.getMessage());
        expenseInfoProducer.sendEventToKafka(expenseInfoEventToPublish(expenseInfoDto));

        return  ResponseEntity.ok(expenseInfoDto);

    }

    private boolean isBankMessage(String msg) {
        if (msg == null || msg.isEmpty()) {
            return false;
        }

        // Convert to lowercase for case-insensitive matching
        msg = msg.toLowerCase();

        // Define keywords that usually appear in bank messages
        String[] keywords = { "bank", "spent", "debit", "debited"};

        // Check for whole-word matches using regex
        for (String word : keywords) {
            String pattern = "\\b" + word + "\\b";
            if (msg.matches(".*" + pattern + ".*")) {
                return true;
            }
        }

        return false;
    }

    private ExpenseInfoEvent expenseInfoEventToPublish(ExpenseInfoDto expenseInfoDto){
        return ExpenseInfoEvent.builder()
                .amount(expenseInfoDto.getAmount())
                .merchant(expenseInfoDto.getMerchant())
                .currency(expenseInfoDto.getCurrency())
                .date(expenseInfoDto.getDate())
                .build();
    }

}
