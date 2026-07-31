package co.edu.uniremington.biblioteca_api.controllers;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> inicio() {
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("api", "Biblioteca API");
        respuesta.put("version", "1.0.0");
        respuesta.put("curso", "Lenguaje de Programacion 3 - IF0122");
        respuesta.put("estado", "en linea");
        respuesta.put("documentacion", "/api");
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("api")
    public ResponseEntity<Map<String, Object>> indice() {
        Map<String, String> recursos = new LinkedHashMap<>();
        recursos.put("libros", "/api/libros");
        recursos.put("libros_disponibles", "/api/libros/disponibles");
        recursos.put("buscar_libro", "/api/libros/buscar?titulo={texto}");
        recursos.put("autores", "/api/autores");
        recursos.put("libros_por_autor", "/api/autores/{id}/libros");
        recursos.put("consola_h2", "/h2-console");

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("api", "Biblioteca API");
        respuesta.put("recursos", recursos);
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("api/salud")
    public ResponseEntity<Map<String, Object>> salud() {
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("estado", "UP");
        respuesta.put("marcaTiempo", LocalDateTime.now());
        return ResponseEntity.ok(respuesta);
    }
}

