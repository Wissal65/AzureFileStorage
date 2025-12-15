package com.mql.cloud.services;

import com.mql.cloud.models.FileModel;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileStorageService {
    
    String uploadFile(MultipartFile file);
    
    List<FileModel> getAllFiles();
    
    // Download a file (returns file as byte array)
    byte[] downloadFile(String filename);
    
    String deleteFile(String filename);
}