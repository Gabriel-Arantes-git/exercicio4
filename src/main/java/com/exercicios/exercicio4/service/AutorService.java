package com.exercicios.exercicio4.service;

import com.exercicios.exercicio4.entity.Autor;
import com.exercicios.exercicio4.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public Autor getById(Long id) {
        return autorRepository.findById(id).orElseThrow(()-> new RuntimeException("Autor nao encontrado"));
    }

    public List<Autor> getAll(){
        return autorRepository.findAll();
    }

    public Autor save(Autor Autor){
        return autorRepository.save(Autor);
    }

    public void deleteById(Long id){
        autorRepository.deleteById(id);
    }


}
