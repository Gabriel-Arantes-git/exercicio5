package com.exercicios.exercicio5.controller;

import com.exercicios.exercicio5.entity.Categoria;
import com.exercicios.exercicio5.service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaEndpoint {

    private final CategoriaService categoriaService;

    public CategoriaEndpoint(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> getLivros(){
        return ResponseEntity.ok().body(categoriaService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> getLivroById(@PathVariable Long id){
        return ResponseEntity.ok().body(categoriaService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Categoria> createLivro(@RequestBody Categoria livro){
        return ResponseEntity.status(201).body(categoriaService.save(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivroById(@PathVariable Long id){
        categoriaService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
