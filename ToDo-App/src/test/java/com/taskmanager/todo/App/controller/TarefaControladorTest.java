package com.taskmanager.todo.App.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.taskmanager.todo.App.entities.Tarefa;
import com.taskmanager.todo.App.service.GerenciadorTarefas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TarefaControlador.class)
class TarefaControladorTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GerenciadorTarefas gerenciadorTarefas;

    @Autowired
    private ObjectMapper objectMapper;

    private Tarefa tarefa;

    @BeforeEach
    void setUp() {
        tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setTitulo("Tarefa de Teste");
        tarefa.setDetalhes("Descrição da Tarefa de Teste");
        tarefa.setSituacao("Pendente");
    }

    @Test
    void testAdicionarTarefa() throws Exception {
        when(gerenciadorTarefas.criarTarefa(any(Tarefa.class))).thenReturn(tarefa);

        mockMvc.perform(post("/api/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(tarefa)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo").value("Tarefa de Teste"));

        verify(gerenciadorTarefas, times(1)).criarTarefa(any(Tarefa.class));
    }

    @Test
    void testObterTodasTarefas() throws Exception {
        List<Tarefa> tarefas = new ArrayList<>();
        tarefas.add(tarefa);

        when(gerenciadorTarefas.listarTodasTarefas()).thenReturn(tarefas);

        mockMvc.perform(get("/api/tarefas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Tarefa de Teste"));

        verify(gerenciadorTarefas, times(1)).listarTodasTarefas();
    }

    @Test
    void testObterTarefaPorId() throws Exception {
        when(gerenciadorTarefas.buscarTarefaPorId(1L)).thenReturn(Optional.of(tarefa));

        mockMvc.perform(get("/api/tarefas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Tarefa de Teste"));

        verify(gerenciadorTarefas, times(1)).buscarTarefaPorId(1L);
    }

    @Test
    void testObterTarefaPorIdNaoEncontrada() throws Exception {
        when(gerenciadorTarefas.buscarTarefaPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tarefas/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testAtualizarTarefa() throws Exception {
        Tarefa tarefaAtualizada = new Tarefa();
        tarefaAtualizada.setTitulo("Tarefa Atualizada");
        tarefaAtualizada.setDetalhes("Descrição Atualizada");
        tarefaAtualizada.setSituacao("Concluída");

        when(gerenciadorTarefas.atualizarTarefa(eq(1L), any(Tarefa.class))).thenReturn(tarefaAtualizada);

        mockMvc.perform(put("/api/tarefas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(tarefaAtualizada)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Tarefa Atualizada"));

        verify(gerenciadorTarefas, times(1)).atualizarTarefa(eq(1L), any(Tarefa.class));
    }

    @Test
    void testAtualizarTarefaNaoEncontrada() throws Exception {
        Tarefa tarefaAtualizada = new Tarefa();
        tarefaAtualizada.setTitulo("Tarefa Atualizada");
        tarefaAtualizada.setDetalhes("Descrição Atualizada");
        tarefaAtualizada.setSituacao("Concluída");

        when(gerenciadorTarefas.atualizarTarefa(eq(99L), any(Tarefa.class))).thenReturn(null);

        mockMvc.perform(put("/api/tarefas/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(tarefaAtualizada)))
                .andExpect(status().isNotFound());
    }

    @Test
    void testRemoverTarefa() throws Exception {
        doNothing().when(gerenciadorTarefas).removerTarefa(1L);

        mockMvc.perform(delete("/api/tarefas/1"))
                .andExpect(status().isNoContent());

        verify(gerenciadorTarefas, times(1)).removerTarefa(1L);
    }

    @Test
    void testAdicionarTarefaComJsonInvalido() throws Exception {
        String jsonInvalido = "{ \"invalido\": }"; // JSON malformado

        mockMvc.perform(post("/api/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonInvalido))
                .andExpect(status().isBadRequest());
    }
}