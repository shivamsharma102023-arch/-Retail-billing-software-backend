package com.Retail_Billing_Software.demo.Service.Service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileStorageService {

    String storeCategoryFile(MultipartFile file) throws IOException;

    String storeItemFile(MultipartFile file) throws IOException;
}
