package com.zikirovamerey.courseplatform.service;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Сервис загрузки и скачивания файлов.
 * Файлы лежат в папке uploads/.
 */
@Service
public class ZikirovaMereyFileService {

    private static final Logger log = LoggerFactory.getLogger(ZikirovaMereyFileService.class);

    @Value("${zikirova.merey.upload.dir}")
    private String uploadDir;

    private Path root;

    @PostConstruct
    public void init() throws IOException {
        root = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(root);
        log.info("Upload dir: {}", root);
    }

    public String store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }
        String original = file.getOriginalFilename();
        String ext = (original != null && original.contains(".")) ? original.substring(original.lastIndexOf('.')) : "";
        String name = UUID.randomUUID() + ext;
        try {
            Files.copy(file.getInputStream(), root.resolve(name));
            log.info("Stored file: {}", name);
            return name;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file: " + e.getMessage());
        }
    }

    public Resource load(String fileName) {
        try {
            Resource r = new UrlResource(root.resolve(fileName).toUri());
            if (!r.exists() || !r.isReadable()) {
                throw new RuntimeException("File not found: " + fileName);
            }
            return r;
        } catch (Exception e) {
            throw new RuntimeException("File not found: " + fileName);
        }
    }
}
