package com.projeto.despesaPessoal.service;

import com.projeto.despesaPessoal.entity.Categoria;
import com.projeto.despesaPessoal.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository){this.categoriaRepository = categoriaRepository;}

    public List<Categoria> listarCategorias(){return categoriaRepository.findAll();}

    public Categoria obterCategoriaPorId(Integer id){return categoriaRepository.findById(id).orElse(null);}

    public Categoria salvarCategoria(Categoria categoria){
        return categoriaRepository.save(categoria);
    }

    public void deletarCategoria(Integer id){
        categoriaRepository.deleteById(id);
    }
}
