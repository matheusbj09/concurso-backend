package com.concurso.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {
    
    // Pasta onde as imagens serão salvas
    private final Path rootLocation = Paths.get("uploads");
    
    public FileStorageService() {
        init();
    }
    
    private void init() {
        try {
            // Cria a pasta se não existir
            Files.createDirectories(rootLocation);
            System.out.println("✅ Pasta 'uploads' criada em: " + rootLocation.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("❌ Erro ao criar pasta 'uploads': " + e.getMessage());
        }
    }
    
    public String storeFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new RuntimeException("Arquivo vazio");
        }
        
        // Gera um nome único para o arquivo
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null && originalFilename.contains(".") 
            ? originalFilename.substring(originalFilename.lastIndexOf("."))
            : "";
        
        String filename = UUID.randomUUID().toString() + extension;
        Path destinationFile = rootLocation.resolve(filename).normalize().toAbsolutePath();
        
        // Salva o arquivo
        Files.copy(file.getInputStream(), destinationFile);
        
        System.out.println("✅ Arquivo salvo: " + filename);
        return filename;
    }
}