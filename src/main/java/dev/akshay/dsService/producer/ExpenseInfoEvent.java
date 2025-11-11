package dev.akshay.dsService.producer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class ExpenseInfoEvent {
    private Double amount;
    private String date;
    private String merchant;
    private String currency;
}
