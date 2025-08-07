package com.example.demo.Entities;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//
//@RestController
//public class UploadController {
//
//    @PostMapping("/upload-file")
//    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
//        System.out.println("Upload endpoint hit!");
//        System.out.println("File Name: " + file.getOriginalFilename());
//        System.out.println("File Size: " + file.getSize());
//
//        if (file.isEmpty()) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body("Request must contain a file.");
//        }
//
//        if (!file.getContentType().equals("jpeg")) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body("Only JPEG image files are allowed.");
//        }
//
//        // Simulate saving the file (you can add real file saving logic here)
//        return ResponseEntity.ok("File uploaded successfully.");
//    }
//}
//
