package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import com.Retail_Billing_Software.demo.Mapper.CategoryMapper;
import com.Retail_Billing_Software.demo.Repository.CategoryRepository;
import com.Retail_Billing_Software.demo.Request.CategoryRequest;
import com.Retail_Billing_Software.demo.Response.CategoryResponse;
import com.Retail_Billing_Software.demo.Service.Service.CategoryService;
import com.Retail_Billing_Software.demo.Service.Service.FileStorageService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService_Impl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;
    private final FileStorageService fileStorageService;

    @Override
    public CategoryResponse addCategory(CategoryRequest request){

        CategoryEntity newCategory = categoryMapper.toEntity(request);

        newCategory = categoryRepository.save(newCategory);

        return categoryMapper.toDto(newCategory);
    }

    @Override
    public List<CategoryResponse> readCategory() {

        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public void deleteCategory(String id) {
        categoryRepository.deleteByCategoryId(id);
    }

    @Override
    @Transactional
    public CategoryResponse uploadCategoryImage(String id, MultipartFile file) {
        CategoryEntity category = categoryRepository.findByCategoryId(id).orElseThrow(()->
            new RuntimeException("Category not fount with id: "+id));
        if(file.isEmpty()){
            throw new IllegalArgumentException("File cannot be empty");
        }
        String contentType = file.getContentType();
        if(!"image/jpeg".equals(contentType)&& !"image/png".equals(contentType)){
            throw new IllegalArgumentException("only JPG and PNG images are allowed");
        }
        if(file.getSize()>5*1024*1024){
            throw new IllegalArgumentException("File size must be less than 5 MB");
        }
        try{
String fileName = fileStorageService.storeCategoryFile(file);
            category.setImage(fileName);
            CategoryEntity updatedCategory = categoryRepository.save(category);
            return categoryMapper.toDto(updatedCategory);
        }catch(IOException e){
throw new RuntimeException("Failed to store profile image",e);
        }
    }
}
