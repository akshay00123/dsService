package dev.akshay.dsService.serializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.akshay.dsService.producer.ExpenseInfoEvent;
import org.apache.kafka.common.serialization.Serializer;

import java.util.Map;

public class ExpenseInfoSerializer implements Serializer<ExpenseInfoEvent> {
    @Override
    public void configure(Map<String, ?> map, boolean b) {
    }

    @Override
    public byte[] serialize(String arg0, ExpenseInfoEvent arg1) {
        byte[] retVal = null;
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            retVal = objectMapper.writeValueAsString(arg1).getBytes();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return retVal;
    }
    @Override public void close() {
    }
}
