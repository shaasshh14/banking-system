package com.shashank.banking_system.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {

    private Long userId;

    private String accountType;

    private Double openingDeposit;
}