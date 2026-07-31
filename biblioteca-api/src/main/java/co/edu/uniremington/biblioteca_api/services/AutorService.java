package co.edu.uniremington.biblioteca_api.services;

import java.util.List;

import co.edu.uniremington.biblioteca_api.models.Autor;
import co.edu.uniremington.biblioteca_api.models.Libro;

public interface AutorService {

    List<Autor> listarTodos();

    Autor buscarPorId(Long id);

    Autor crear(Autor autor);

    Autor actualizar(Long id, Autor autor);

    void eliminar(Long id);

    List<Libro> listarLibrosDeAutor(Long id);
}
