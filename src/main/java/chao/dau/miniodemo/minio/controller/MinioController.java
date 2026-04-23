package chao.dau.miniodemo.minio.controller;

import chao.dau.miniodemo.minio.service.MinioService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class MinioController {

    private final MinioService minioService;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws Exception {
        String fileName = minioService.uploadFile(file);
        return ResponseEntity.ok("Uploaded: " + fileName);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<InputStreamResource> download(@PathVariable String fileName) throws Exception {
        InputStream stream = minioService.downloadFile(fileName);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(stream));
    }

    @DeleteMapping("/{fileName}")
    public ResponseEntity<String> delete(@PathVariable String fileName) throws Exception {
        minioService.deleteFile(fileName);
        return ResponseEntity.ok("Deleted: " + fileName);
    }

    @GetMapping("/url/{fileName}")
    public ResponseEntity<String> getUrl(@PathVariable String fileName) throws Exception {
        String url = minioService.getPresignedUrl(fileName);
        return ResponseEntity.ok(url);
    }
}