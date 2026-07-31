package co.edu.uniremington.biblioteca_api.services.impl;

import co.edu.uniremington.biblioteca_api.exceptions.RecursosNoEncontradosException;
import co.edu.uniremington.biblioteca_api.models.Autor;
import co.edu.uniremington.biblioteca_api.models.Libro;
import co.edu.uniremington.biblioteca_api.repositorys.AutorRepository;
import co.edu.uniremington.biblioteca_api.services.AutorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorServiceImpl implements AutorService {

    private final AutorRepository autorRepository;

    public AutorServiceImpl(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Override
    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    @Override
    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursosNoEncontradosException(
                        "No existe un autor con id " + id));
    }

    @Override
    public Autor crear(Autor autor) {
        return autorRepository.save(autor);
    }

    @Override
    public Autor actualizar(Long id, Autor autor) {
        Autor autorExistente = buscarPorId(id);
        autorExistente.setNombre(autor.getNombre());
        autorExistente.setNacionalidad(autor.getNacionalidad());
        return autorRepository.save(autorExistente);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        autorRepository.deleteById(id);
    }

    @Override
    public List<Libro> listarLibrosDeAutor(Long id) {
        Autor autor = buscarPorId(id);
        return autor.getLibros();
    }
}
