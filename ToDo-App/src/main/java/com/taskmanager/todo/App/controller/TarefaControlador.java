package com.taskmanager.todo.App.controller;

import com.taskmanager.todo.App.entities.Tarefa;
import com.taskmanager.todo.App.service.GerenciadorTarefas;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaControlador {

    @Autowired
    private GerenciadorTarefas gerenciadorTarefas;

    @PostMapping
    public ResponseEntity<Tarefa> adicionarTarefa(@Valid @RequestBody Tarefa tarefa) {
        return new ResponseEntity<>(gerenciadorTarefas.criarTarefa(tarefa), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Tarefa>> obterTodasTarefas() {
        return new ResponseEntity<>(gerenciadorTarefas.listarTodasTarefas(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> obterTarefaPorId(@PathVariable Long id) {
        return gerenciadorTarefas.buscarTarefaPorId(id)
                .map(tarefa -> new ResponseEntity<>(tarefa, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        Tarefa tarefaAtualizada = gerenciadorTarefas.atualizarTarefa(id, tarefa);
        if (tarefaAtualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(tarefaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerTarefa(@PathVariable Long id) {
        gerenciadorTarefas.removerTarefa(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
