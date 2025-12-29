package com.example.challenge_literalura.services;

import com.example.challenge_literalura.models.AutorModel;
import com.example.challenge_literalura.repositories.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepository autorRepository;

    public AutorService(
            AutorRepository autorRepository
    ){
        this.autorRepository = autorRepository;
    }

    public List<AutorModel> ListarAutores(){
        return autorRepository.findAll();
    }

    public List<AutorModel> ListarAutorVivoEmAno(int ano){
        return autorRepository.BuscarAutorVivoNoAno(ano);
    }

}
