package se331.camtpassport.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import se331.camtpassport.util.CloudStorageHelper;
import java.io.IOException;

@RestController
@RequiredArgsConstructor
public class UploadController {
    final CloudStorageHelper cloudStorageHelper;

    @PostMapping("/api/v1/upload-image")
    public ResponseEntity<String> uploadImage(@RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
        if (file == null || file.isEmpty() || !CloudStorageHelper.isSupportedImage(file.getContentType())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only PNG, JPEG, GIF or WEBP images are allowed");
        }
        return ResponseEntity.ok(cloudStorageHelper.uploadImage(file));
    }
}
