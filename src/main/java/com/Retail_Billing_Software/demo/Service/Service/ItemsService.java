package com.Retail_Billing_Software.demo.Service.Service;

import com.Retail_Billing_Software.demo.Request.ItemsRequest;
import com.Retail_Billing_Software.demo.Response.CategoryResponse;
import com.Retail_Billing_Software.demo.Response.ItemsResponse;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface ItemsService {

    ItemsResponse addItems(ItemsRequest req);
    List<ItemsResponse> readItems();
    void deleteItems(String itemId);
    ItemsResponse uploadCategoryImage(String id, MultipartFile file);

    long countByCategoryId(String categoryId);


}
