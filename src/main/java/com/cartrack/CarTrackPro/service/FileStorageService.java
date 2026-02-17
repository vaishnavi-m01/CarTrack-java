package com.cartrack.CarTrackPro.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path fileStorageLocation;

    public FileStorageService() {
        this.fileStorageLocation = Paths.get("uploads").toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new RuntimeException("Could not create the directory where the uploaded files will be stored.", ex);
        }
    }

    public String storeFile(MultipartFile file) {
        String originalFileName = file.getOriginalFilename();
        // Sanitize filename: remove spaces and problematic characters
        String sanitizedName = originalFileName != null ? originalFileName.replaceAll("[\\s%]", "_") : "file";

        String fileName = UUID.randomUUID().toString() + "_" + sanitizedName;
        try {
            if (fileName.contains("..")) {
                throw new RuntimeException("Sorry! Filename contains invalid path sequence " + fileName);
            }

            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            return fileName;
        } catch (IOException ex) {
            throw new RuntimeException("Could not store file " + fileName + ". Please try again!", ex);
        }
    }

    public void deleteFile(String fileIdentifier) {
        if (fileIdentifier == null || fileIdentifier.isEmpty()) {
            return;
        }

        String fileName = fileIdentifier;
        // If it's a full URL, extract the last part (filename)
        if (fileIdentifier.contains("/")) {
            fileName = fileIdentifier.substring(fileIdentifier.lastIndexOf("/") + 1);
        }

        try {
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.deleteIfExists(targetLocation);
        } catch (IOException ex) {
            System.err.println("Could not delete file " + fileName + ": " + ex.getMessage());
        }
    }

    public String getFullUrl(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return null;
        }
        if (fileName.startsWith("http")) {
            return fileName;
        }

        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/")
                .path(fileName)
                .toUriString();
    }
}
