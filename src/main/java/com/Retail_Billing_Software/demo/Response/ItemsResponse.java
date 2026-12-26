package com.Retail_Billing_Software.demo.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemsResponse {

    private String itemId;

    private String name;

    private BigDecimal price;

    private String description;

    private  String bgColor;

    private String categoryId;

    private String categoryName;

    private String image;

    private Timestamp createAt;

    private Timestamp updatedAt;

}
