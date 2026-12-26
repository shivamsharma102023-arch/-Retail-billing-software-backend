package com.Retail_Billing_Software.demo.Mapper;


import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import com.Retail_Billing_Software.demo.Request.CategoryRequest;
import com.Retail_Billing_Software.demo.Response.CategoryResponse;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CategoryMapper {

    public CategoryEntity toEntity(CategoryRequest request){
      return CategoryEntity.builder()
                .name(request.getName())
              .categoryId(UUID.randomUUID().toString())
                .description(request.getDescription())
              .image(request.getImage())
                .bgColor(request.getBgColor())
                .build();
    }


    public CategoryResponse toDto(CategoryEntity category){

     return CategoryResponse.builder()
                .name(category.getName())
                .categoryId(category.getCategoryId())
                .description(category.getDescription())
                .bgColor(category.getBgColor())
                .image(category.getImage())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .build();
    }

}
