package co.edu.uniremington.biblioteca_api.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.uniremington.biblioteca_api.models.Autor;



public interface AutorRepository extends JpaRepository<Autor, Long> {

}
