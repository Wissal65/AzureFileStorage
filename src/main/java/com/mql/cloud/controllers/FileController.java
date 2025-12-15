package com.mql.cloud.controllers;

import com.mql.cloud.models.FileModel;
import com.mql.cloud.services.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class FileController {

	@Autowired
	private FileStorageService fileStorageService;

	@GetMapping("/")
	public String index(Model model) {
		List<FileModel> files = fileStorageService.getAllFiles();
		model.addAttribute("files", files);
		return "index";
	}

	@PostMapping("/upload")
	public String uploadFile(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes) {

		if (file.isEmpty()) {
			redirectAttributes.addFlashAttribute("message", "Please select a file to upload");
			redirectAttributes.addFlashAttribute("alertClass", "alert-danger");
			return "redirect:/";
		}

		String message = fileStorageService.uploadFile(file);
		redirectAttributes.addFlashAttribute("message", message);

		if (message.startsWith("Failed")) {
			redirectAttributes.addFlashAttribute("alertClass", "alert-danger");
		} else {
			redirectAttributes.addFlashAttribute("alertClass", "alert-success");
		}

		return "redirect:/";
	}

	@GetMapping("/download/{filename}")
	public ResponseEntity<ByteArrayResource> downloadFile(@PathVariable String filename) {

		byte[] data = fileStorageService.downloadFile(filename);
		ByteArrayResource resource = new ByteArrayResource(data);

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
				.contentType(MediaType.APPLICATION_OCTET_STREAM).contentLength(data.length).body(resource);
	}

	@PostMapping("/delete/{filename}")
	public String deleteFile(@PathVariable String filename, RedirectAttributes redirectAttributes) {

		String message = fileStorageService.deleteFile(filename);

		if (message.startsWith("Failed")) {
			redirectAttributes.addFlashAttribute("alertClass", "alert-danger");
		} else {
			redirectAttributes.addFlashAttribute("alertClass", "alert-success");
		}

		redirectAttributes.addFlashAttribute("message", message);

		return "redirect:/";
	}
}