package com.taskmanager.todo.App.service;

import com.taskmanager.todo.App.entities.Tarefa;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface GerenciadorTarefas {
    Tarefa criarTarefa(Tarefa tarefa);

    List<Tarefa> listarTodasTarefas();

    Optional<Tarefa> buscarTarefaPorId(Long id);

    Tarefa atualizarTarefa(Long id, Tarefa tarefa);

    void removerTarefa(Long id);

    List<Tarefa> buscarTarefasPorSituacao(String situacao);

    List<Tarefa> buscarTarefasPorTitulo(String titulo);

    List<Tarefa> buscarTarefasPorDetalhes(String detalhes);

    List<Tarefa> buscarTarefasPorSituacaoOrdenadaPorDataCriacao(String situacao);

    List<Tarefa> buscarTarefasCriadasApos(Instant data);

    List<Tarefa> buscarTarefasAtualizadasApos(Instant data);

    List<Tarefa> buscarTarefasPorTituloESituacao(String titulo, String situacao);

    List<Tarefa> realizarBuscaAvancada(String titulo, String situacao, Instant dataInicial);

    Long contarTarefasPorSituacao(String situacao);

    void removerTarefasPorSituacao(String situacao);
}
