package com.taskmanager.todo.App.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "tarefas")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String titulo;

    private String detalhes;

    private String situacao;

    private String anotacoes;

    @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
    private Instant dataCriacao;

    @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
    private Instant dataAtualizacao;

    public Tarefa() {
    }

    public Tarefa(Long id, String titulo, String detalhes, String situacao, String anotacoes) {
        this.id = id;
        this.titulo = titulo;
        this.detalhes = detalhes;
        this.situacao = situacao;
        this.anotacoes = anotacoes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public String getAnotacoes() {
        return anotacoes;
    }

    public void setAnotacoes(String anotacoes) {
        this.anotacoes = anotacoes;
    }

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    public Instant getDataCriacao() {
        return dataCriacao;
    }

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    public Instant getDataAtualizacao() {
        return dataAtualizacao;
    }

    @PrePersist
    public void antesDeSalvar() {
        dataCriacao = truncarParaSegundos(Instant.now());
    }

    @PreUpdate
    public void antesDeAtualizar() {
        dataAtualizacao = truncarParaSegundos(Instant.now());
    }

    private Instant truncarParaSegundos(Instant instante) {
        return instante.truncatedTo(ChronoUnit.SECONDS);
    }

    public boolean verificarDataAtualizacao(Instant data) {
        Instant atual = Instant.now();
        return data.compareTo(atual) >= 0;
    }
}
