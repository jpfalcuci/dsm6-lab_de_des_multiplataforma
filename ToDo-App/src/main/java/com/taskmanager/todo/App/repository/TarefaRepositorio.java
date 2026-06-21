package com.taskmanager.todo.App.repository;

import com.taskmanager.todo.App.entities.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Repository
public interface TarefaRepositorio extends JpaRepository<Tarefa, Long> {

    List<Tarefa> findBySituacao(String situacao);

    List<Tarefa> findByTituloContainingIgnoreCase(String titulo);

    List<Tarefa> findByDetalhesContainingIgnoreCase(String detalhes);

    List<Tarefa> findBySituacaoOrderByDataCriacaoDesc(String situacao);

    List<Tarefa> findByDataCriacaoAfter(Instant data);

    List<Tarefa> findByDataAtualizacaoAfter(Instant data);

    List<Tarefa> findByTituloContainingIgnoreCaseAndSituacao(String titulo, String situacao);


    @Query("SELECT t FROM Tarefa t WHERE (:titulo IS NULL OR LOWER(t.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))) " +
            "AND (:situacao IS NULL OR t.situacao = :situacao) " +
            "AND (:dataInicial IS NULL OR t.dataCriacao >= :dataInicial)")
    List<Tarefa> buscarTarefas(@Param("titulo") String titulo,
                               @Param("situacao") String situacao,
                               @Param("dataInicial") Instant dataInicial);

    Long countBySituacao(String situacao);

    @Transactional
    void deleteBySituacao(String situacao);
}
