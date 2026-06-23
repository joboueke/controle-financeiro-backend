package com.projeto.despesaPessoal.controller;

import com.projeto.despesaPessoal.entity.Categoria;
import com.projeto.despesaPessoal.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/categoria")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){this.categoriaService = categoriaService;}

    @GetMapping(value = "/listarCategorias")
    public ResponseEntity <List<Categoria>> listarCategorias(){
        return new ResponseEntity<>(categoriaService.listarCategorias(), HttpStatus.OK);
    }

    @GetMapping(value = "/obterCategoriaPorId/{idCategoria}")
    public ResponseEntity <Categoria> obterCategoriaPorId(@PathVariable Integer idCategoria){
        return ResponseEntity.ok(categoriaService.obterCategoriaPorId(idCategoria));
    }
    @PostMapping("/adicionarCategoria")
    public ResponseEntity<Categoria> adicionarCategoria(@RequestBody Categoria categoria){
        Categoria novaCategoria = categoriaService.salvarCategoria(categoria);
        return new ResponseEntity<>(novaCategoria, HttpStatus.CREATED);
    }

    @PutMapping("/editarCategoria")
    public ResponseEntity<Categoria> editarCategoria(@RequestBody Categoria categoria){
        Categoria categoriaAtualizada = categoriaService.salvarCategoria(categoria);
        return ResponseEntity.ok(categoriaAtualizada);
    }

    @DeleteMapping("/apagarCategoria/{id}")
    public ResponseEntity<Void> apagarCategoria(@PathVariable Integer id){
        categoriaService.deletarCategoria(id);
        return ResponseEntity.noContent().build();
    }
}
