package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Service.Service.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public String storeCategoryFile(MultipartFile file)
            throws IOException {
        return storeFile(file, "categories");
    }

    @Override
    public String storeItemFile(MultipartFile file)
            throws IOException {
        return storeFile(file, "items");
    }

    private String storeFile(
            MultipartFile file, String folderName)
            throws IOException {

        Path uploadPath = Paths.get(uploadDir)
                .resolve(folderName)
                .normalize();

        Files.createDirectories(uploadPath);

        String originalFileName =
                StringUtils.cleanPath(file.getOriginalFilename());

        String fileExtension = "";
        int dotIndex = originalFileName.lastIndexOf(".");

        if (dotIndex > 0) {
            fileExtension =
                    originalFileName.substring(dotIndex);
        }

        String fileName =
                UUID.randomUUID() + fileExtension;

        Path targetLocation =
                uploadPath.resolve(fileName).normalize();

        if (!targetLocation.startsWith(uploadPath)) {
            throw new IOException("Invalid file path");
        }

        Files.copy(
                file.getInputStream(),
                targetLocation,
                StandardCopyOption.REPLACE_EXISTING
        );

        System.out.println(
                "Image saved at: " +
                        targetLocation.toAbsolutePath()
        );

        // Database mein relative path return hoga
        return folderName + "/" + fileName;
    }
}
