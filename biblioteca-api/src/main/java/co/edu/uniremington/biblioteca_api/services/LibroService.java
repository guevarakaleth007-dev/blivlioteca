package co.edu.uniremington.biblioteca_api.services;

import java.util.List;

import co.edu.uniremington.biblioteca_api.models.Libro;

public interface LibroService {

    List<Libro> listarTodos();

    Libro buscarPorId(Long id);

    Libro crear(Libro libro);

    Libro actualizar(Long id, Libro libro);

    void eliminar(Long id);

    List<Libro> buscarPorTitulo(String titulo);

    List<Libro> listarDisponibles();

    Libro cambiarDisponibilidad(Long id, boolean disponible);
}

