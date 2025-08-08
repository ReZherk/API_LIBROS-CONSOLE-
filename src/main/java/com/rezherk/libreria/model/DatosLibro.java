package com.rezherk.libreria.model;


import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;


@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibro(
        int id,
        @JsonAlias("title") String titulo,
        List<DatosAutor> authors,
        List<String> summaries,
        List<String> subjects,
        List<String> bookshelves,
        List<String> languages,
        boolean copyright,
        @JsonAlias("media_type") String tipoMedio,
        Map<String, String> formats,
        @JsonAlias("download_count") int descargas
) {}


