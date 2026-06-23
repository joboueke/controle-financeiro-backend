package com.projeto.despesaPessoal.service;

import com.projeto.despesaPessoal.entity.Transacao;
import com.projeto.despesaPessoal.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransacaoService {
    private final TransacaoRepository transacaoRepository;

    public TransacaoService(TransacaoRepository transacaoRepository){this.transacaoRepository = transacaoRepository;}

    public List<Transacao> listarTransacoes(){
        return transacaoRepository.findAll();
    }

    public Transacao obterTransacaoPorId(Integer id){
        return transacaoRepository.findById(id).orElse(null);
    }

    public Transacao salvarTransacao(Transacao transacao){
        return transacaoRepository.save(transacao);
    }

    public Transacao atualizarTransacao(Transacao transacao){
        return transacaoRepository.save(transacao);
    }

    public void deletarTransacao(Integer id){
        transacaoRepository.deleteById(id);
    }
}
