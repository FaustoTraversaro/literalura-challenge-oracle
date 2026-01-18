package com.alura.Interalura;

import com.alura.Interalura.principal.Principal;
import com.alura.Interalura.repository.AutorRepository;
import com.alura.Interalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InteraluraApplication implements CommandLineRunner {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository; // <-- Inyección del nuevo repositorio

    public static void main(String[] args) {
        SpringApplication.run(InteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Pasamos ambos repositorios a la clase Principal
        Principal principal = new Principal(libroRepository, autorRepository);
        principal.muestraElMenu();
    }
}
