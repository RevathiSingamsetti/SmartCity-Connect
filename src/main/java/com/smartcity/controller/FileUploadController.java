package com.smartcity.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FileUploadController {

    private final Path uploadPath =
            Paths.get("src/main/resources/uploads");

    @PostMapping("/upload")
    public ResponseEntity<?> uploadPhoto(
            @RequestParam("file") MultipartFile file) {

        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Please select a photo"));
            }

            Set<String> allowedTypes = Set.of(
                    "image/jpeg",
                    "image/png",
                    "image/webp"
            );

            if (!allowedTypes.contains(file.getContentType())) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Only JPG, PNG and WEBP images are allowed"));
            }

            String originalName = file.getOriginalFilename();
            String extension = originalName.substring(
                    originalName.lastIndexOf(".")).toLowerCase();

            if (!Set.of(".jpg", ".jpeg", ".png", ".webp").contains(extension)) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Invalid image extension"));
            }

            Files.createDirectories(uploadPath);

            String fileName = UUID.randomUUID() + extension;

            Path destination = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(), destination,
                    StandardCopyOption.REPLACE_EXISTING);

            return ResponseEntity.ok(Map.of(
                    "message", "Photo uploaded successfully",
                    "photoUrl", "/uploads/" + fileName
            ));

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Photo upload failed"));
        }
    }
}