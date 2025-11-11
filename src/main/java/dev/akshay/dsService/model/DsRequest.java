package dev.akshay.dsService.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DsRequest {
    private String username;
    private String message;
}
