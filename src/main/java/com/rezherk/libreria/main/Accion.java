package com.rezherk.libreria.main;

import com.rezherk.libreria.entity.Autor;
import com.rezherk.libreria.entity.Libro;
import com.rezherk.libreria.model.RespuestaGutendex;
import com.rezherk.libreria.service.AutorService;
import com.rezherk.libreria.service.ConsumoAPI;
import com.rezherk.libreria.service.ConvierteDatos;
import com.rezherk.libreria.service.LibroService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Accion {


    private final LibroService libroService;
    private final AutorService autorService;
    private final Scanner teclado = new Scanner(System.in);

    // Constructor inyectando ambos servicios
    public Accion(LibroService libroService, AutorService autorService) {
        this.libroService = libroService;
        this.autorService = autorService;
    }

    public void buscarLibroPorTitulo() {
        System.out.print("¿Qué título deseas buscar? ");
        String titulo = teclado.nextLine();

        String json = new ConsumoAPI().obtenerDatos("https://gutendex.com/books?search=" + titulo);
        RespuestaGutendex respuesta = new ConvierteDatos().obtenerDatos(json, RespuestaGutendex.class);

        respuesta.results().forEach(libro -> {
            libroService.guardarDesdeDatosLibro(libro);
            System.out.println("Libro guardado: " + libro.titulo());
        });
    }

    @Transactional
    public void listarLibrosRegistrados() {
        libroService.listarLibros().forEach(libro -> {
            System.out.println("Título: " + libro.getTitulo());
            System.out.println("Descargas: " + libro.getDescargas());
            System.out.println("Autores: " + libro.getAutores().stream()
                    .map(a -> a.getNombre())
                    .toList());
            System.out.print("Idiomas: ");
            libro.getLanguages().forEach(lang -> System.out.print(lang + " "));
            System.out.println();

            System.out.println("URL: " + libro.getHtmlUrl());
            System.out.println("-".repeat(40));
        });
    }

    @Transactional
    public void listarAutoresRegistrados() {
        List<Autor> autores = autorService.listarTodos();
        autores.forEach(autor -> {
            System.out.println("Nombre: " + autor.getNombre());
            System.out.println("Nacimiento: " + autor.getAnioNacimiento());
            System.out.println("Muerte: " + autor.getAnioMuerte());
            System.out.println("--------------------");
        });
    }

    @Transactional
    public void listarAutoresVivosEnUnAnio() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el año a consultar: ");
        int anio = scanner.nextInt();

        List<Autor> autores = autorService.buscarAutoresVivosEn(anio);
        autores.forEach(autor -> {
            System.out.println("Nombre: " + autor.getNombre());
            System.out.println("Nacimiento: " + autor.getAnioNacimiento());
            System.out.println("Muerte: " + autor.getAnioMuerte());
            System.out.println("--------------------");
        });
    }

    @Transactional
    public void listarLibrosPorIdioma() {
        System.out.print("Ingrese el idioma (ej: 'en', 'es', 'fr'): ");
        String idioma = teclado.nextLine();

        List<Libro> libros = libroService.buscarPorIdioma(idioma);
        libros.forEach(libro -> {
            System.out.println("Título: " + libro.getTitulo());
            System.out.println("Idiomas:");
            libro.getLanguages().forEach(lang -> System.out.println(" - " + lang));
            System.out.println("--------------------------");
        });
    }


}
