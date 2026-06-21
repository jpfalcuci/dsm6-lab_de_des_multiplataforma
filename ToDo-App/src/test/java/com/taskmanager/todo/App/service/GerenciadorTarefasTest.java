package com.taskmanager.todo.App.service;

import com.taskmanager.todo.App.entities.Tarefa;
import com.taskmanager.todo.App.repository.TarefaRepositorio;
import com.taskmanager.todo.App.service.implementation.GerenciadorTarefasImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GerenciadorTarefasTest {

    @Mock
    private TarefaRepositorio tarefaRepositorio;

    @InjectMocks
    private GerenciadorTarefasImpl gerenciadorTarefas;

    private Tarefa tarefa;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setTitulo("Tarefa de Teste");
        tarefa.setDetalhes("Descrição da Tarefa de Teste");
        tarefa.setSituacao("Pendente");
    }

    @Test
    void testCriarTarefa() {
        when(tarefaRepositorio.save(any(Tarefa.class))).thenReturn(tarefa);

        Tarefa tarefaSalva = gerenciadorTarefas.criarTarefa(tarefa);

        assertEquals(tarefa.getTitulo(), tarefaSalva.getTitulo());
        verify(tarefaRepositorio, times(1)).save(any(Tarefa.class));
    }

    @Test
    void testListarTodasTarefas() {
        List<Tarefa> tarefas = new ArrayList<>();
        tarefas.add(tarefa);

        when(tarefaRepositorio.findAll()).thenReturn(tarefas);

        List<Tarefa> listaTarefas = gerenciadorTarefas.listarTodasTarefas();

        assertEquals(1, listaTarefas.size());
        verify(tarefaRepositorio, times(1)).findAll();
    }

    @Test
    void testBuscarTarefaPorId() {
        when(tarefaRepositorio.findById(1L)).thenReturn(Optional.of(tarefa));

        Optional<Tarefa> tarefaRetornada = gerenciadorTarefas.buscarTarefaPorId(1L);

        assertTrue(tarefaRetornada.isPresent());
        assertEquals(tarefa.getTitulo(), tarefaRetornada.get().getTitulo());
        verify(tarefaRepositorio, times(1)).findById(1L);
    }

    @Test
    void testAtualizarTarefa() {
        Tarefa tarefaAtualizada = new Tarefa();
        tarefaAtualizada.setTitulo("Tarefa Atualizada");
        tarefaAtualizada.setDetalhes("Descrição Atualizada");
        tarefaAtualizada.setSituacao("Concluída");

        when(tarefaRepositorio.findById(1L)).thenReturn(Optional.of(tarefa));
        when(tarefaRepositorio.save(any(Tarefa.class))).thenReturn(tarefa);

        Tarefa resultado = gerenciadorTarefas.atualizarTarefa(1L, tarefaAtualizada);

        assertEquals(tarefaAtualizada.getTitulo(), resultado.getTitulo());
        verify(tarefaRepositorio, times(1)).findById(1L);
        verify(tarefaRepositorio, times(1)).save(any(Tarefa.class));
    }

    @Test
    void testRemoverTarefa() {
        when(tarefaRepositorio.findById(1L)).thenReturn(Optional.of(tarefa));
        doNothing().when(tarefaRepositorio).delete(any(Tarefa.class));

        gerenciadorTarefas.removerTarefa(1L);

        verify(tarefaRepositorio, times(1)).findById(1L);
        verify(tarefaRepositorio, times(1)).delete(any(Tarefa.class));
    }
}
