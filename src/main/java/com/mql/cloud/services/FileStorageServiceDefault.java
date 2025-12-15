package com.mql.cloud.services;

import com.mql.cloud.config.StorageConfig;
import com.mql.cloud.models.FileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Profile("local")
public class FileStorageServiceDefault implements FileStorageService {

	@Autowired
	private StorageConfig storageConfig;

	@Override
	public String uploadFile(MultipartFile file) {
		try {
			// Create folder if not exists
			storageConfig.createUploadFolder();

			// Get filename
			String filename = file.getOriginalFilename();

			// Save file
			File destinationFile = new File(storageConfig.getUploadDir() + File.separator + filename);
			file.transferTo(destinationFile);

			return "File uploaded successfully: " + filename;

		} catch (IOException e) {
			return "Failed to upload file: " + e.getMessage();
		}
	}

	@Override
	public List<FileModel> getAllFiles() {
		List<FileModel> fileList = new ArrayList<>();

		File folder = new File(storageConfig.getUploadDir());
		File[] files = folder.listFiles();

		if (files != null) {
			for (File file : files) {
				if (file.isFile()) {
					FileModel fileModel = new FileModel();
					fileModel.setFilename(file.getName());
					fileModel.setSize(file.length());

					fileList.add(fileModel);
				}
			}
		}

		return fileList;
	}

	@Override
	public byte[] downloadFile(String filename) {
		try {
			File file = new File(storageConfig.getUploadDir() + File.separator + filename);
			return Files.readAllBytes(file.toPath());

		} catch (IOException e) {
			throw new RuntimeException("Failed to download file: " + e.getMessage());
		}
	}

	@Override
	public String deleteFile(String filename) {
		try {
			File file = new File(storageConfig.getUploadDir() + File.separator + filename);

			if (file.exists() && file.delete()) {
				return "File deleted successfully: " + filename;
			} else {
				return "Failed to delete file: File not found";
			}

		} catch (Exception e) {
			return "Failed to delete file: " + e.getMessage();
		}
	}
}