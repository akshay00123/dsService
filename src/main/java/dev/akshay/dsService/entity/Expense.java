package dev.akshay.dsService.entity;

import lombok.Data;

@Data
public class Expense {
    private Double amount;
    private String date;
    private String merchant;
    private String currency;
}
