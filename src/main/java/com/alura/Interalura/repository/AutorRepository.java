package com.alura.Interalura.repository;

import com.alura.Interalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Modificación: Se usa >= para incluir autores que fallecieron en el mismo año consultado
    @Query("SELECT a FROM Autor a WHERE a.fechaDeNacimiento <= :anio AND (a.fechaDeFallecimiento >= :anio OR a.fechaDeFallecimiento IS NULL)")
    List<Autor> autoresVivosEnDeterminadoAnio(int anio);
}
