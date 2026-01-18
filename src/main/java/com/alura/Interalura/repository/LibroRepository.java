package com.alura.Interalura.repository;

import com.alura.Interalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByIdioma(String idioma);

    long countByIdioma(String idioma);
}
