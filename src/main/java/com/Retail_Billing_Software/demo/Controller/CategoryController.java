package com.Retail_Billing_Software.demo.Controller;

import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import com.Retail_Billing_Software.demo.Mapper.CategoryMapper;
import com.Retail_Billing_Software.demo.Request.CategoryRequest;
import com.Retail_Billing_Software.demo.Response.CategoryResponse;
import com.Retail_Billing_Software.demo.Service.Service.CategoryService;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponse> addCategory(@RequestBody CategoryRequest request){

        CategoryResponse response = categoryService.addCategory(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> readCategory() {

        List<CategoryResponse> responses =
                categoryService.readCategory();

        return ResponseEntity.ok(responses);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable String id){
        categoryService.deleteCategory(id);
return ResponseEntity.ok("Category Delete Successfully");
    }

    @SecurityRequirement(name = "bearerAuth")
    @PostMapping(value = "/{id}/image",
    consumes =  MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CategoryResponse> uploadImage(@PathVariable String id , @RequestParam("file") MultipartFile file){
return ResponseEntity.ok(categoryService.uploadCategoryImage(id , file));
    }

}
