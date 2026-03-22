package com.exercicios.exercicio5.service;

import com.exercicios.exercicio5.entity.Categoria;
import com.exercicios.exercicio5.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria getById(Long id) {
        return categoriaRepository.findById(id).orElseThrow(()-> new RuntimeException("Categoria nao encontrado"));
    }

    public List<Categoria> getAll(){
        return categoriaRepository.findAll();
    }

    public Categoria save(Categoria Categoria){
        return categoriaRepository.save(Categoria);
    }

    public void deleteById(Long id){
        categoriaRepository.deleteById(id);
    }


}
