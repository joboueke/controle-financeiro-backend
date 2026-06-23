package com.projeto.despesaPessoal.repository;

import com.projeto.despesaPessoal.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
