package com.Retail_Billing_Software.demo.Request;

import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemsRequest {

    private String name;

    private BigDecimal price;

    private String description;

    private String image;

    private  String bgColor;

    private String categoryId;

}
