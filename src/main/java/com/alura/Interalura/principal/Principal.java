package com.alura.Interalura.principal;

import com.alura.Interalura.model.Autor;
import com.alura.Interalura.model.DatosGutendex;
import com.alura.Interalura.model.DatosLibro;
import com.alura.Interalura.model.Libro;
import com.alura.Interalura.repository.AutorRepository;
import com.alura.Interalura.repository.LibroRepository;
import com.alura.Interalura.service.ConsumoAPI;
import com.alura.Interalura.service.ConvierteDatos;

import java.util.Scanner;

public class Principal {
    private static final String URL_BASE = "https://gutendex.com/books/";
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    private Scanner teclado = new Scanner(System.in);

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    1 - Buscar libro por título (API y guardar)
                    2 - Listar libros registrados
                    3 - Listar libros por idioma
                    4 - Listar autores registrados
                    5 - Listar autores vivos en un determinado año
                    6 - Generar estadísticas de la BD
                    0 - Salir
                    """;
            System.out.println(menu);
            try {
                opcion = teclado.nextInt();
            } catch (Exception e) {
                opcion = -1;
            }
            teclado.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    buscarLibroWeb();
                    break;
                case 2:
                    mostrarLibrosRegistrados();
                    break;
                case 3:
                    buscarLibrosPorIdioma();
                    break;
                case 4:
                    mostrarAutoresRegistrados();
                    break;
                case 5:
                    mostrarAutoresVivos();
                    break;
                case 6:
                    generarEstadisticas();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida, intente nuevamente.");
            }
        }
    }

    private void buscarLibroWeb() {
        System.out.println("Ingrese el nombre del libro que desea buscar:");
        var tituloLibro = teclado.nextLine();
        // Nota: Si deseas ver el JSON para debug, puedes descomentar la siguiente línea:
        // System.out.println(consumoAPI.obtenerDatos(URL_BASE + "?search=" + tituloLibro.replace(" ", "+")));

        var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + tituloLibro.replace(" ", "+"));
        var datosBusqueda = conversor.obtenerDatos(json, DatosGutendex.class);

        if (datosBusqueda != null && datosBusqueda.getResultados() != null && !datosBusqueda.getResultados().isEmpty()) {
            DatosLibro datosLibro = datosBusqueda.getResultados().get(0);
            Libro libro = new Libro(datosLibro);

            // Verificamos si tiene autores antes de asignar
            if (!datosLibro.getAutores().isEmpty()) {
                Autor autor = new Autor(datosLibro.getAutores().get(0));
                libro.setAutor(autor);
            }

            libroRepository.save(libro);
            System.out.println("Libro guardado exitosamente:\n" + libro);
        } else {
            System.out.println("Libro no encontrado");
        }
    }

    private void mostrarLibrosRegistrados() {
        var libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private void buscarLibrosPorIdioma() {
        System.out.println("Ingrese el idioma para buscar los libros:");
        System.out.println("es - español");
        System.out.println("en - inglés");
        System.out.println("fr - francés");
        System.out.println("pt - portugués");
        var idioma = teclado.nextLine();
        var libros = libroRepository.findByIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados en ese idioma.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private void mostrarAutoresRegistrados() {
        var autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    // MÉTODO MODIFICADO CON VALIDACIÓN Y MANEJO DE ERRORES
    private void mostrarAutoresVivos() {
        System.out.println("Ingrese el año vivo de autor(es) que desea buscar:");
        try {
            var anio = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer

            // Validación de número negativo
            if (anio < 0) {
                System.out.println("El año no puede ser negativo.");
                return;
            }

            var autores = autorRepository.autoresVivosEnDeterminadoAnio(anio);
            if (autores.isEmpty()) {
                System.out.println("No se encontraron autores vivos en el año " + anio);
            } else {
                System.out.println("--- AUTORES VIVOS EN EL AÑO " + anio + " ---");
                autores.forEach(System.out::println);
                System.out.println("---------------------------------------");
            }
        } catch (Exception e) {
            System.out.println("Dato inválido: Debe ingresar un número entero (ej: 1950).");
            teclado.nextLine(); // Limpiar el scanner para evitar bucle infinito
        }
    }

    private void generarEstadisticas() {
        System.out.println("--- ESTADÍSTICAS DE LA BASE DE DATOS ---");
        var cantidadEs = libroRepository.countByIdioma("es");
        System.out.println("Cantidad de libros en Español (es): " + cantidadEs);

        var cantidadEn = libroRepository.countByIdioma("en");
        System.out.println("Cantidad de libros en Inglés (en): " + cantidadEn);
        System.out.println("----------------------------------------");
    }
}