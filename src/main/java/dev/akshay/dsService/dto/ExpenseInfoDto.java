package dev.akshay.dsService.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExpenseInfoDto {


    @NonNull
    private Double amount;

    private String date;
    private String merchant;
    private String currency;


}
