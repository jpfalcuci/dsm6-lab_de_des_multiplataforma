package com.taskmanager.todo.App.service.implementation;

import com.taskmanager.todo.App.entities.Tarefa;
import com.taskmanager.todo.App.repository.TarefaRepositorio;
import com.taskmanager.todo.App.service.GerenciadorTarefas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class GerenciadorTarefasImpl implements GerenciadorTarefas {

    @Autowired
    private TarefaRepositorio tarefaRepositorio;

    @Override
    @Transactional
    public Tarefa criarTarefa(Tarefa tarefa) {
        return tarefaRepositorio.save(tarefa);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> listarTodasTarefas() {
        return tarefaRepositorio.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tarefa> buscarTarefaPorId(Long id) {
        return tarefaRepositorio.findById(id);
    }

    @Override
    @Transactional
    public Tarefa atualizarTarefa(Long id, Tarefa detalhes) {
        Tarefa tarefa = tarefaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id " + id));

        tarefa.setTitulo(detalhes.getTitulo());
        tarefa.setDetalhes(detalhes.getDetalhes());
        tarefa.setSituacao(detalhes.getSituacao());
        tarefa.setAnotacoes(detalhes.getAnotacoes());
        tarefa.antesDeAtualizar();

        return tarefaRepositorio.save(tarefa);
    }

    @Override
    @Transactional
    public void removerTarefa(Long id) {
        Tarefa tarefa = tarefaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id " + id));

        tarefaRepositorio.delete(tarefa);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasPorSituacao(String situacao) {
        return tarefaRepositorio.findBySituacao(situacao);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasPorTitulo(String titulo) {
        return tarefaRepositorio.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasPorDetalhes(String detalhes) {
        return tarefaRepositorio.findByDetalhesContainingIgnoreCase(detalhes);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasPorSituacaoOrdenadaPorDataCriacao(String situacao) {
        return tarefaRepositorio.findBySituacaoOrderByDataCriacaoDesc(situacao);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasCriadasApos(Instant data) {
        return tarefaRepositorio.findByDataCriacaoAfter(data);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasAtualizadasApos(Instant data) {
        return tarefaRepositorio.findByDataAtualizacaoAfter(data);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscarTarefasPorTituloESituacao(String titulo, String situacao) {
        return tarefaRepositorio.findByTituloContainingIgnoreCaseAndSituacao(titulo, situacao);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> realizarBuscaAvancada(String titulo, String situacao, Instant dataInicial) {
        return tarefaRepositorio.buscarTarefas(titulo, situacao, dataInicial);
    }

    @Override
    @Transactional(readOnly = true)
    public Long contarTarefasPorSituacao(String situacao) {
        return tarefaRepositorio.countBySituacao(situacao);
    }

    @Override
    @Transactional
    public void removerTarefasPorSituacao(String situacao) {
        tarefaRepositorio.deleteBySituacao(situacao);
    }
}
