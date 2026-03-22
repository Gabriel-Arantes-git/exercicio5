package com.exercicios.exercicio5.repository;

import com.exercicios.exercicio5.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
