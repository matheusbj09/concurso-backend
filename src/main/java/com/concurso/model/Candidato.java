package com.concurso.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidatos")
public class Candidato {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nome;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String telefone;
    
    @Column(nullable = false, length = 1000)
    private String concursosAprovados;
    
    @Column(nullable = false)
    private String imagemPath;
    
    @Column(nullable = false)
    private LocalDateTime dataCadastro = LocalDateTime.now();
    
    // Construtor padrão (obrigatório para JPA)
    public Candidato() {}
    
    // Construtor com parâmetros
    public Candidato(String nome, String email, String telefone, 
                     String concursosAprovados, String imagemPath) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.concursosAprovados = concursosAprovados;
        this.imagemPath = imagemPath;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getConcursosAprovados() { return concursosAprovados; }
    public void setConcursosAprovados(String concursosAprovados) { 
        this.concursosAprovados = concursosAprovados; 
    }
    
    public String getImagemPath() { return imagemPath; }
    public void setImagemPath(String imagemPath) { this.imagemPath = imagemPath; }
    
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { 
        this.dataCadastro = dataCadastro; 
    }
    
    // Método toString para debugging
    @Override
    public String toString() {
        return "Candidato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '\'' +
                ", dataCadastro=" + dataCadastro +
                '}';
    }
}