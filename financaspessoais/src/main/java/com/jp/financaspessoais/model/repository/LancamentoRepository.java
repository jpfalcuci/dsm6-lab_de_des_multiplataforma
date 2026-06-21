package com.jp.financaspessoais.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jp.financaspessoais.model.entity.Lancamento;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
	
}
