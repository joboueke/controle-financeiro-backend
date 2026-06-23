package com.projeto.despesaPessoal.controller;

import com.projeto.despesaPessoal.entity.Transacao;
import com.projeto.despesaPessoal.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacao")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService){
        this.transacaoService = transacaoService;
    }

    @GetMapping("/listarTransacoes")
    public ResponseEntity<List<Transacao>> listarTransacoes(){
        return new ResponseEntity<>(transacaoService.listarTransacoes(), HttpStatus.OK);
    }

    @GetMapping("/obterTransacaoPorId/{id}")
    public ResponseEntity<Transacao> obterTransacaoPorId(@PathVariable Integer id){
        return ResponseEntity.ok(transacaoService.obterTransacaoPorId(id));
    }

    @PostMapping("/adicionarTransacao")
    public ResponseEntity<Transacao> adicionarTransacao(@RequestBody Transacao transacao){
        Transacao novaTransacao = transacaoService.salvarTransacao(transacao);
        return new ResponseEntity<>(novaTransacao, HttpStatus.CREATED);
    }

    @PutMapping("/editarTransacao")
    public ResponseEntity<Transacao> editarTransacao(@RequestBody Transacao transacao){
        Transacao transacaoAtualizada = transacaoService.atualizarTransacao(transacao);
        return ResponseEntity.ok(transacaoAtualizada);
    }

    @DeleteMapping("/apagarTransacao/{id}")
    public ResponseEntity<Void> apagarTransacao(@PathVariable Integer id){
        transacaoService.deletarTransacao(id);
        return ResponseEntity.noContent().build();
    }
}