package com.rezherk.libreria.repository;

import com.rezherk.libreria.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Integer> {

    @Query("SELECT l FROM Libro l JOIN l.languages lang WHERE lang = :idioma")
    List<Libro> buscarPorIdioma(@Param("idioma") String idioma);

}
