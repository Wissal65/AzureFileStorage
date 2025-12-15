package com.mql.cloud.services;

import com.azure.storage.blob.*;
import com.azure.storage.blob.models.*;
import com.mql.cloud.models.FileModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@Profile("azure")
public class FileStorageServiceAzure implements FileStorageService {

    @Value("${azure.storage.connection.string}")
    private String connectionString;

    @Value("${azure.storage.container.name}")
    private String containerName;

    private BlobContainerClient getContainerClient() {
        BlobServiceClient blobServiceClient = new BlobServiceClientBuilder()
                .connectionString(connectionString)
                .buildClient();
        return blobServiceClient.getBlobContainerClient(containerName);
    }

    @Override
    public String uploadFile(MultipartFile file) {
        try {
            String filename = file.getOriginalFilename();
            BlobContainerClient containerClient = getContainerClient();
            BlobClient blobClient = containerClient.getBlobClient(filename);

            // Upload the file
            blobClient.upload(file.getInputStream(), file.getSize(), true);

            return "File uploaded successfully: " + filename;

        } catch (IOException e) {
            return "Failed to upload file: " + e.getMessage();
        } catch (Exception e) {
            return "Failed to upload file to Azure: " + e.getMessage();
        }
    }

    @Override
    public List<FileModel> getAllFiles() {
        List<FileModel> fileList = new ArrayList<>();

        try {
            BlobContainerClient containerClient = getContainerClient();

            for (BlobItem blobItem : containerClient.listBlobs()) {
                FileModel fileModel = new FileModel();
                fileModel.setFilename(blobItem.getName());
                fileModel.setSize(blobItem.getProperties().getContentLength());
                fileList.add(fileModel);
            }

        } catch (Exception e) {
            System.err.println("Failed to list files: " + e.getMessage());
        }

        return fileList;
    }

    @Override
    public byte[] downloadFile(String filename) {
        try {
            BlobContainerClient containerClient = getContainerClient();
            BlobClient blobClient = containerClient.getBlobClient(filename);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            blobClient.downloadStream(outputStream);

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Failed to download file: " + e.getMessage());
        }
    }

    @Override
    public String deleteFile(String filename) {
        try {
            BlobContainerClient containerClient = getContainerClient();
            BlobClient blobClient = containerClient.getBlobClient(filename);

            blobClient.delete();
            return "File deleted successfully: " + filename;

        } catch (Exception e) {
            return "Failed to delete file: " + e.getMessage();
        }
    }
}
