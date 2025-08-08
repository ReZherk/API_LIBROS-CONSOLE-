package com.rezherk.libreria.service;

import com.rezherk.libreria.entity.Autor;
import com.rezherk.libreria.repository.AutorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AutorService{
    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public List<Autor> buscarAutoresVivosEn(int anio) {
        return autorRepository.buscarAutoresVivosEn(anio);
    }

}
