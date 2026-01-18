package com.alura.Interalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    private String idioma;
    private Double numeroDeDescargas;

    public Libro(){}

    public Libro(DatosLibro datosLibro){
        this.titulo = datosLibro.getTitulo();
        this.numeroDeDescargas = datosLibro.getNumeroDeDescargas();
        if (datosLibro.getIdiomas() != null && !datosLibro.getIdiomas().isEmpty()) {
            this.idioma = datosLibro.getIdiomas().get(0);
        } else {
            this.idioma = "Desconocido";
        }
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return  "----- LIBRO -----\n" +
                "Título: " + titulo + "\n" +
                "Autor: " + (autor != null ? autor.getNombre() : "Desconocido") + "\n" +
                "Idioma: " + idioma + "\n" +
                "Descargas: " + numeroDeDescargas + "\n" +
                "-----------------";
    }

    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
}
