package com.Retail_Billing_Software.demo.Mapper;

import com.Retail_Billing_Software.demo.Entity.Items;
import com.Retail_Billing_Software.demo.Request.ItemsRequest;
import com.Retail_Billing_Software.demo.Response.ItemsResponse;
import lombok.AllArgsConstructor;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@AllArgsConstructor
public class ItemsMapper {

    public Items toEntity(ItemsRequest req){
    return  Items.builder()
            .itemId(UUID.randomUUID().toString())
                .name(req.getName())
                .price(req.getPrice())
                .description(req.getDescription())
                .image(req.getImage())
            .bgColor(req.getBgColor())
                .build();
    }

    public ItemsResponse toDTO(Items req){

       return ItemsResponse.builder()
                .itemId(req.getItemId())
                .name(req.getName())
                .price(req.getPrice())
                .description(req.getDescription())
                .image(req.getImage())
               .bgColor(req.getBgColor())
                .categoryName(req.getCategory().getName())
                .categoryId(req.getCategory().getCategoryId())
                .createAt(req.getCreatedAt())
                .updatedAt(req.getUpdatedAt())
                .build();
    }

}
