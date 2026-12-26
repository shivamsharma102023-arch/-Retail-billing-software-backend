package com.Retail_Billing_Software.demo.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RazorpayOrderResponse {

    private String id;
    private String entity;
    private Integer amount;
    private String currency;
    private String status;
    private Date created_At;
    private String receipt;
}
