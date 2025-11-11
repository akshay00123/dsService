package dev.akshay.dsService.services;

import dev.akshay.dsService.dto.ExpenseInfoDto;
import dev.akshay.dsService.entity.Expense;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                    You are an expert extraction algorithm.
                    Extract only relevant information about an expense from the given text.
                    If you do not know the value of an attribute, return null.
                    Respond strictly in valid JSON format matching the Expense class fields.
                    """)
                .build();
    }

    public ExpenseInfoDto processMessage(String msg) {
        ExpenseInfoDto expenseDto = chatClient.prompt()
                .user(msg)
                .call()
                .entity(ExpenseInfoDto.class);

        return expenseDto ;
    }
}
