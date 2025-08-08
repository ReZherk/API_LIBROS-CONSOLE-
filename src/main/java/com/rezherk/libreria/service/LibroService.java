package com.rezherk.libreria.service;

import com.rezherk.libreria.entity.Autor;
import com.rezherk.libreria.entity.Libro;
import com.rezherk.libreria.model.DatosAutor;
import com.rezherk.libreria.model.DatosLibro;
import com.rezherk.libreria.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public void guardarDesdeDatosLibro(DatosLibro dl) {
        Libro libro = new Libro();
        libro.setId(dl.id());
        libro.setTitulo(dl.titulo());
        libro.setSubjects(dl.subjects());
        libro.setTipoMedio(dl.tipoMedio());
        libro.setCopyright(dl.copyright());
        libro.setDescargas(dl.descargas());
        libro.setLanguages(dl.languages());
        libro.setHtmlUrl(dl.formats().get("text/html"));

        List<Autor> autores = dl.authors().stream().map(da -> {
            Autor autor = new Autor();
            autor.setNombre(da.name());
            autor.setAnioNacimiento(da.birth_year());
            autor.setAnioMuerte(da.death_year());
            return autor;
        }).collect(Collectors.toList());

        libro.setAutores(autores);

        libroRepository.save(libro);
    }

    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    public List<Libro> buscarPorIdioma(String idioma) {
        return libroRepository.buscarPorIdioma(idioma);
    }

}
