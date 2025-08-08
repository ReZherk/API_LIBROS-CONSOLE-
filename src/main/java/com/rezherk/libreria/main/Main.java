package com.rezherk.libreria.main;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Main {

    private final Accion accion;
    private final Scanner teclado = new Scanner(System.in);

    public Main(Accion accion) {
        this.accion = accion;
    }

    public void mostrarElMenu() {
        int opcion = -1;
        while (opcion != 0) {
            var menu = """
                    1 - Buscar libro por titulo 
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> accion.buscarLibroPorTitulo();
                case 2 -> accion.listarLibrosRegistrados();
                case 3 -> accion.listarAutoresRegistrados();
                case 4 -> accion.listarAutoresVivosEnUnAnio();
                case 5 -> accion.listarLibrosPorIdioma();
                case 0 -> System.out.println("¡Gracias por usar la aplicación!");
            }

        }
    }
}
