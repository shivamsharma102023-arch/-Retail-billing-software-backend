package com.Retail_Billing_Software.demo.Service.Service;

import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import com.Retail_Billing_Software.demo.Request.CategoryRequest;
import com.Retail_Billing_Software.demo.Response.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CategoryService {
 CategoryResponse addCategory(CategoryRequest request);
 List<CategoryResponse> readCategory();
 void deleteCategory (String id);
 CategoryResponse uploadCategoryImage(String id, MultipartFile file);
}
