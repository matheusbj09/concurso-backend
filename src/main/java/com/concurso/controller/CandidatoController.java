package com.concurso.controller;

import com.concurso.model.Candidato;
import com.concurso.repository.CandidatoRepository;
import com.concurso.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/candidatos")
@CrossOrigin(origins = "*") // Permite todas as origens (apenas para desenvolvimento)
public class CandidatoController {
    
    @Autowired
    private CandidatoRepository candidatoRepository;
    
    @Autowired
    private FileStorageService fileStorageService;
    
    // Rota de teste
    @GetMapping("/health")
    public String healthCheck() {
        return "🚀 API de Concursos Públicos está funcionando!";
    }
    
    // Cadastrar novo candidato
    @PostMapping
    public ResponseEntity<?> cadastrarCandidato(
            @RequestParam("nome") String nome,
            @RequestParam("email") String email,
            @RequestParam("telefone") String telefone,
            @RequestParam("concursosAprovados") String concursosAprovados,
            @RequestParam("imagem") MultipartFile imagem) {
        
        try {
            System.out.println("📥 Recebendo cadastro: " + email);
            
            // Validação básica
            if (candidatoRepository.existsByEmail(email)) {
                return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Email já cadastrado"));
            }
            
            if (imagem.isEmpty()) {
                return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Imagem é obrigatória"));
            }
            
            // Salva a imagem
            String filename = fileStorageService.storeFile(imagem);
            
            // Cria e salva o candidato
            Candidato candidato = new Candidato();
            candidato.setNome(nome);
            candidato.setEmail(email);
            candidato.setTelefone(telefone);
            candidato.setConcursosAprovados(concursosAprovados);
            candidato.setImagemPath(filename);
            
            Candidato saved = candidatoRepository.save(candidato);
            
            System.out.println("✅ Candidato cadastrado: " + saved.getId());
            
            // Retorna resposta de sucesso
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Candidato cadastrado com sucesso!");
            response.put("id", saved.getId());
            response.put("imagemUrl", "/uploads/" + filename);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.err.println("❌ Erro no cadastro: " + e.getMessage());
            e.printStackTrace();
            
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Erro interno: " + e.getMessage()));
        }
    }
    
    // Listar todos os candidatos
    @GetMapping
    public ResponseEntity<List<Candidato>> listarCandidatos() {
        List<Candidato> candidatos = candidatoRepository.findAll();
        System.out.println("📋 Listando " + candidatos.size() + " candidatos");
        return ResponseEntity.ok(candidatos);
    }
    
    // Buscar candidato por ID
    @GetMapping("/{id}")
    public ResponseEntity<Candidato> buscarCandidato(@PathVariable Long id) {
        return candidatoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}