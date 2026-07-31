package co.edu.uniremington.biblioteca_api.repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.uniremington.biblioteca_api.models.Libro;


public interface LibroRepository extends JpaRepository<Libro, Long> {

    boolean existsByIsbn(String isbn);

    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    List<Libro> findByDisponibleTrue();
}
