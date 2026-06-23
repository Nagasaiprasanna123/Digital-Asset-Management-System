package com.example.demo.controller;

import java.io.IOException;
import java.util.List;
import java.io.File;
import java.io.FileInputStream;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.Asset;
import com.example.demo.service.AssetService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestPart;

@RestController
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping("/assets")
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public Asset uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        return assetService.uploadFile(file);
    }
    @GetMapping("/assets/download/{id}")
    public ResponseEntity<InputStreamResource> downloadFile(@PathVariable Long id) throws IOException {

        File file = assetService.getFile(id);

        if (file == null || !file.exists()) {
            return ResponseEntity.notFound().build();
        }

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=" + file.getName())
                .contentLength(file.length())
                .body(resource);
    }
    @DeleteMapping("/assets/{id}")
    public String deleteAsset(@PathVariable Long id) {
        return assetService.deleteAsset(id);
    }
    @GetMapping("/assets/search")
    public List<Asset> searchAssets(@RequestParam String fileName) {
        return assetService.searchAssets(fileName);
    }
    @PutMapping("/assets/{id}")
    public Asset updateAsset(@PathVariable Long id,
                             @RequestParam String fileName) {

        return assetService.updateAsset(id, fileName);
    }
    @PostMapping(value = "/upload/multiple", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<Asset> uploadMultipleFiles(

            @RequestPart("files") MultipartFile[] files)

            throws IOException {

        return assetService.uploadFiles(files);
    }
}