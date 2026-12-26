package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import com.Retail_Billing_Software.demo.Entity.Items;
import com.Retail_Billing_Software.demo.Mapper.ItemsMapper;
import com.Retail_Billing_Software.demo.Repository.CategoryRepository;
import com.Retail_Billing_Software.demo.Repository.ItemsRepository;
import com.Retail_Billing_Software.demo.Request.ItemsRequest;
import com.Retail_Billing_Software.demo.Response.ItemsResponse;
import com.Retail_Billing_Software.demo.Service.Service.FileStorageService;
import com.Retail_Billing_Software.demo.Service.Service.ItemsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemsServiceImpl implements ItemsService {

    private final ItemsMapper itemsMapper;
    private final ItemsRepository itemsRepository;
    private final CategoryRepository categoryRepository;
    private final FileStorageService fileStorageService;

    @Override
    public ItemsResponse addItems(ItemsRequest req) {

        CategoryEntity category = categoryRepository
                .findByCategoryId(req.getCategoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        Items item = itemsMapper.toEntity(req);
        item.setCategory(category);
        item = itemsRepository.save(item);
        return itemsMapper.toDTO(item);
    }

    @Override
    public List<ItemsResponse> readItems() {
        return itemsRepository.findAll()
                .stream()
                .map(itemsMapper::toDTO)
                .toList();
    }

    @Override
    @Transactional
    public void deleteItems(String itemId) {
        itemsRepository.deleteByItemId(itemId);
    }

    @Override
    public ItemsResponse uploadCategoryImage(String id, MultipartFile file) {
        Items item = itemsRepository.findByItemId(id).orElseThrow(()->
                new RuntimeException("item not fount with id: "+id));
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
            String fileName = fileStorageService.storeItemFile(file);
            item.setImage(fileName);
            Items updatedItem = itemsRepository.save(item);
            return itemsMapper.toDTO(updatedItem);
        }catch(IOException e){
            throw new RuntimeException("Failed to store profile image",e);
        }
    }


    @Override
    public long countByCategoryId(String categoryId) {
        return itemsRepository.countByCategory_CategoryId(categoryId);
    }

}
