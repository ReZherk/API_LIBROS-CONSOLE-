package com.rezherk.libreria.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;



@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosAutor(
        Long id,
        String name,
        Integer birth_year,
        Integer death_year
) {
}


