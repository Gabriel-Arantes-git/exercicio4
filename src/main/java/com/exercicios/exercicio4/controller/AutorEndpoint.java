package com.exercicios.exercicio4.controller;

import com.exercicios.exercicio4.entity.Autor;
import com.exercicios.exercicio4.service.AutorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autors")
public class AutorEndpoint {

    private final AutorService autorService;

    public AutorEndpoint(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public ResponseEntity<List<Autor>> getLivros(){
        return ResponseEntity.ok().body(autorService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Autor> getLivroById(@PathVariable Long id){
        return ResponseEntity.ok().body(autorService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Autor> createLivro(@RequestBody Autor livro){
        return ResponseEntity.status(201).body(autorService.save(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivroById(@PathVariable Long id){
        autorService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
