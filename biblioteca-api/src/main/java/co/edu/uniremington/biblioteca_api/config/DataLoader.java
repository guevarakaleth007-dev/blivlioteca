package co.edu.uniremington.biblioteca_api.config;

import co.edu.uniremington.biblioteca_api.models.Autor;
import co.edu.uniremington.biblioteca_api.models.Libro;
import co.edu.uniremington.biblioteca_api.repositorys.AutorRepository;
import co.edu.uniremington.biblioteca_api.repositorys.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final LibroRepository libroRepository;

    public DataLoader(AutorRepository autorRepository, LibroRepository libroRepository) {
        this.autorRepository = autorRepository;
        this.libroRepository = libroRepository;
    }

    @Override
    public void run(String... args) {
        // Evita duplicar los datos cada vez que DevTools reinicia la app
        if (autorRepository.count() > 0) {
            return;
        }

        Autor garciaMarquez = autorRepository.save(new Autor(null, "Gabriel García Márquez", "Colombiana"));
        Autor orwell = autorRepository.save(new Autor(null, "George Orwell", "Británica"));
        Autor kawabata = autorRepository.save(new Autor(null, "Yasunari Kawabata", "Japonesa"));
        Autor christie = autorRepository.save(new Autor(null, "Agatha Christie", "Británica"));

        libroRepository.save(new Libro(null, "Cien años de soledad", "9780307474728", 1967, 471, true, garciaMarquez));
        libroRepository.save(new Libro(null, "El coronel no tiene quien le escriba", "9788497592208", 1961, 96, true, garciaMarquez));
        libroRepository.save(new Libro(null, "1984", "9780451524935", 1949, 328, true, orwell));
        libroRepository.save(new Libro(null, "Rebelión en la granja", "9780451526342", 1945, 112, false, orwell));
        libroRepository.save(new Libro(null, "País de nieve", "9780679761044", 1956, 175, true, kawabata));
        libroRepository.save(new Libro(null, "Kioto", "9784101006038", 1962, 220, false, kawabata));
        libroRepository.save(new Libro(null, "Asesinato en el Orient Express", "9780062073501", 1934, 256, true, christie));
        libroRepository.save(new Libro(null, "Diez negritos", "9780062073488", 1939, 264, true, christie));
    }
}
