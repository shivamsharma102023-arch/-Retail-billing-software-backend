package com.Retail_Billing_Software.demo.Controller;

import com.Retail_Billing_Software.demo.Request.ItemsRequest;
import com.Retail_Billing_Software.demo.Response.CategoryResponse;
import com.Retail_Billing_Software.demo.Response.ItemsResponse;
import com.Retail_Billing_Software.demo.Service.Service.ItemsService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/items")
public class ItemsController {

    private final ItemsService itemsService;

    @PostMapping
    public ResponseEntity<ItemsResponse> addItems(@RequestBody ItemsRequest req){

        ItemsResponse response = itemsService.addItems(req);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<ItemsResponse>> readItemsAll(){

        List<ItemsResponse> responses = itemsService.readItems();

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/{itemId}")
    @Transactional
    public ResponseEntity<String> deleteItems(@PathVariable String itemId){
        itemsService.deleteItems(itemId);
        return ResponseEntity.ok("Item delete Successfully");
    }

    @SecurityRequirement(name = "bearerAuth")
    @PostMapping(value = "/{id}/image",
            consumes =  MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ItemsResponse> uploadImage(@PathVariable String id , @RequestParam("file") MultipartFile file){
        return ResponseEntity.ok(itemsService.uploadCategoryImage(id , file));
    }

    @GetMapping("/category/{id}/count")
    public ResponseEntity<Long> countByCategoryId(
            @PathVariable String id) {

        return ResponseEntity.ok(
                itemsService.countByCategoryId(id)
        );
    }
}
