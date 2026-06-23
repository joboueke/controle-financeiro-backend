package com.projeto.despesaPessoal.repository;

import com.projeto.despesaPessoal.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository <Transacao, Integer> {
}
