package co.edu.uniremington.biblioteca_api.services.impl;

import co.edu.uniremington.biblioteca_api.exceptions.RecursoDuplicadoException;
import co.edu.uniremington.biblioteca_api.exceptions.RecursosNoEncontradosException;
import co.edu.uniremington.biblioteca_api.models.Libro;
import co.edu.uniremington.biblioteca_api.repositorys.LibroRepository;
import co.edu.uniremington.biblioteca_api.services.LibroService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;

    public LibroServiceImpl(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Override
    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    @Override
    public Libro buscarPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradosException(
                        "No existe un libro con id " + id));
    }

    @Override
    public Libro crear(Libro libro) {
        if (libroRepository.existsByIsbn(libro.getIsbn())) {
            throw new RecursoDuplicadoException(
                    "Ya existe un libro con el ISBN " + libro.getIsbn());
        }
        return libroRepository.save(libro);
    }

    @Override
    public Libro actualizar(Long id, Libro libro) {
        Libro libroExistente = buscarPorId(id);
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setIsbn(libro.getIsbn());
        libroExistente.setAnioPublicacion(libro.getAnioPublicacion());
        libroExistente.setNumeroPaginas(libro.getNumeroPaginas());
        libroExistente.setDisponible(libro.getDisponible());
        libroExistente.setAutor(libro.getAutor());
        return libroRepository.save(libroExistente);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        libroRepository.deleteById(id);
    }

    @Override
    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    public List<Libro> listarDisponibles() {
        return libroRepository.findByDisponibleTrue();
    }

    @Override
    public Libro cambiarDisponibilidad(Long id, boolean disponible) {
        Libro libroExistente = buscarPorId(id);
        libroExistente.setDisponible(disponible);
        return libroRepository.save(libroExistente);
    }
}
