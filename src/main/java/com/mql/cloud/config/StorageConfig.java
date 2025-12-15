package com.mql.cloud.config;
import org.springframework.context.annotation.Configuration;
import java.io.File;

@Configuration
public class StorageConfig {
    
    private String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";
    
    public String getUploadDir() {
        return uploadDir;
    }
    
    public void createUploadFolder() {
        File folder = new File(uploadDir);
        if (!folder.exists()) {
            folder.mkdirs();
            System.out.println("Upload folder created at: " + uploadDir);
        }
    }
}