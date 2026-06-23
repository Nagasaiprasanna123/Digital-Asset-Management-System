package com.example.demo.service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.Asset;
import com.example.demo.repository.AssetRepository;

@Service
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public Asset uploadFile(MultipartFile file) throws IOException {

        // Check if file is empty
        if (file.isEmpty()) {
            throw new RuntimeException("Please select a file.");
        }

        // Maximum file size = 10 MB
        if (file.getSize() > 10 * 1024 * 1024) {
            throw new RuntimeException("File size must not exceed 10 MB.");
        }

        // Allow only specific file types
        String fileName = file.getOriginalFilename().toLowerCase();

        if (!(fileName.endsWith(".pdf")
                || fileName.endsWith(".jpg")
                || fileName.endsWith(".jpeg")
                || fileName.endsWith(".png")
                || fileName.endsWith(".doc")
                || fileName.endsWith(".docx"))) {

            throw new RuntimeException("Only PDF, JPG, PNG, DOC and DOCX files are allowed.");
        }

        File folder = new File(uploadDir);

        if (!folder.exists()) {
            folder.mkdirs();
        }

     // Check duplicate file
        File destination = new File(uploadDir, file.getOriginalFilename());

        if (destination.exists()) {
            throw new RuntimeException(
                "A file with the name '" + file.getOriginalFilename() + "' already exists."
            );
        }

        System.out.println("Upload Directory = " + uploadDir);
        System.out.println("File Name = " + file.getOriginalFilename());
        System.out.println("Destination = " + destination.getAbsolutePath());

        file.transferTo(destination);

        Asset asset = new Asset();
        asset.setFileName(file.getOriginalFilename());
        asset.setFileType(file.getContentType());
        asset.setFileSize(file.getSize());
        asset.setFilePath(destination.getAbsolutePath());
        asset.setUploadDate(LocalDateTime.now());

        return assetRepository.save(asset);
    }

    public List<Asset> uploadFiles(MultipartFile[] files) throws IOException {

        if (files == null || files.length == 0) {
            throw new RuntimeException("Please select at least one file.");
        }

        List<Asset> assets = new ArrayList<>();

        for (MultipartFile file : files) {

            if (file.isEmpty()) {
                continue;
            }

            assets.add(uploadFile(file));
        }

        return assets;
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id).orElse(null);
    }

    public File getFile(Long id) {

        Asset asset = getAssetById(id);

        if (asset == null) {
            return null;
        }

        return new File(asset.getFilePath());
    }

    public String deleteAsset(Long id) {

        Asset asset = assetRepository.findById(id).orElse(null);

        if (asset == null) {
            return "Asset not found";
        }

        File file = new File(asset.getFilePath());

        if (file.exists()) {
            file.delete();
        }

        assetRepository.delete(asset);

        return "Asset deleted successfully";
    }

    public List<Asset> searchAssets(String fileName) {
        return assetRepository.findByFileNameContainingIgnoreCase(fileName);
    }

    public Asset updateAsset(Long id, String newFileName) {

        Asset asset = assetRepository.findById(id).orElse(null);

        if (asset == null) {
            return null;
        }

        asset.setFileName(newFileName);

        return assetRepository.save(asset);
    }
}