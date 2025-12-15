package com.mql.cloud.models;

public class FileModel {
	private String filename;
	private long size;

	// Constructors
	public FileModel() {
	}

	public FileModel(String filename, long size) {
		this.filename = filename;
		this.size = size;
	}

	// Getters and Setters
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public long getSize() {
		return size;
	}

	public void setSize(long size) {
		this.size = size;
	}

	// Helper method to get file size in readable format
	public String getFormattedSize() {
		if (size < 1024)
			return size + " B";
		if (size < 1024 * 1024)
			return String.format("%.2f KB", size / 1024.0);
		return String.format("%.2f MB", size / (1024.0 * 1024.0));
	}
	
	// Add this method to your FileModel class
	public String getFileType() {
	    if (filename == null) return "file";
	    
	    String extension = "";
	    int lastDot = filename.lastIndexOf('.');
	    if (lastDot > 0) {
	        extension = filename.substring(lastDot + 1).toLowerCase();
	    }
	    
	    // Images
	    if (extension.matches("jpg|jpeg|png|gif|bmp|svg|webp")) {
	        return "image";
	    }
	    // Videos
	    else if (extension.matches("mp4|avi|mkv|mov|wmv|flv|webm")) {
	        return "video";
	    }
	    // Audio
	    else if (extension.matches("mp3|wav|ogg|flac|aac")) {
	        return "audio";
	    }
	    // Documents
	    else if (extension.matches("pdf")) {
	        return "pdf";
	    }
	    else if (extension.matches("doc|docx")) {
	        return "word";
	    }
	    else if (extension.matches("xls|xlsx")) {
	        return "excel";
	    }
	    else if (extension.matches("ppt|pptx")) {
	        return "powerpoint";
	    }
	    else if (extension.matches("txt")) {
	        return "text";
	    }
	    // Archives
	    else if (extension.matches("zip|rar|7z|tar|gz")) {
	        return "archive";
	    }
	    // Code files
	    else if (extension.matches("java|py|js|html|css|cpp|c|php")) {
	        return "code";
	    }
	    // Default
	    else {
	        return "file";
	    }
	}
}