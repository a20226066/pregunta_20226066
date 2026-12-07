package com.example.gameshop4.controller;

import com.example.gameshop4.entity.Juego;
import com.example.gameshop4.repository.JuegoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api/orders")
public class JuegoRestController {

    private final JuegoRepository juegoRepository;

    public JuegoRestController(JuegoRepository juegoRepository) {
        this.juegoRepository = juegoRepository;
    }

    // 1. LISTAR TODOS LOS JUEGOS
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<HashMap<String, Object>> listarJuegos() {
        HashMap<String, Object> response = new LinkedHashMap<>();
        response.put("result", "success");
        response.put("data", juegoRepository.findAll());
        return ResponseEntity.ok(response);
    }

    // 2. OBTENER UN JUEGO POR ID
    @GetMapping(value = {"/{id}", "/"}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<HashMap<String, Object>> obtenerJuego(@PathVariable(value = "id", required = false) String idStr) {
        if (idStr == null || idStr.isBlank()) {
            return responderError();
        }
        try {
            int id = Integer.parseInt(idStr);
            Optional<Juego> optJuego = juegoRepository.findById(id);
            if (optJuego.isPresent()) {
                HashMap<String, Object> response = new LinkedHashMap<>();
                response.put("result", "success");
                response.put("data", optJuego.get());
                return ResponseEntity.ok(response);
            } else {
                return responderError();
            }
        } catch (NumberFormatException e) {
            return responderError();
        }
    }

    // 3. CREAR UN JUEGO (TOTAL)
    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<HashMap<String, Object>> crearJuego(@RequestBody Juego juego) {
        if (!camposCompletos(juego)) {
            return responderError();
        }

        juego.setIdjuego(null);
        Juego guardado = juegoRepository.save(juego);

        HashMap<String, Object> data = new HashMap<>();
        data.put("new_id", guardado.getIdjuego());

        HashMap<String, Object> response = new LinkedHashMap<>();
        response.put("result", "success");
        response.put("data", data);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 4. ACTUALIZAR UN JUEGO (TOTAL)
    @PutMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<HashMap<String, Object>> actualizarJuego(@RequestBody Juego juego) {
        if (juego.getIdjuego() == null || juego.getIdjuego() <= 0 || !camposCompletos(juego)) {
            return responderError();
        }

        Optional<Juego> optJuego = juegoRepository.findById(juego.getIdjuego());
        if (optJuego.isEmpty()) {
            return responderError();
        }

        juegoRepository.save(juego);

        HashMap<String, Object> data = new HashMap<>();
        data.put("updated_id", juego.getIdjuego());

        HashMap<String, Object> response = new LinkedHashMap<>();
        response.put("result", "success");
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    // 5. ELIMINAR UN JUEGO POR ID
    @DeleteMapping(value = {"/{id}", "/"}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<HashMap<String, Object>> eliminarJuego(@PathVariable(value = "id", required = false) String idStr) {
        if (idStr == null || idStr.isBlank()) {
            return responderError();
        }
        try {
            int id = Integer.parseInt(idStr);
            if (juegoRepository.existsById(id)) {
                juegoRepository.deleteById(id);

                HashMap<String, Object> data = new HashMap<>();
                data.put("deleted_id", id);

                HashMap<String, Object> response = new LinkedHashMap<>();
                response.put("result", "success");
                response.put("data", data);
                return ResponseEntity.ok(response);
            } else {
                return responderError();
            }
        } catch (NumberFormatException e) {
            return responderError();
        }
    }

    private boolean camposCompletos(Juego j) {
        return j.getNombre() != null && !j.getNombre().isBlank()
                && j.getDescripcion() != null && !j.getDescripcion().isBlank()
                && j.getPrecio() != null
                && j.getImage() != null && !j.getImage().isBlank()
                && j.getGenero() != null && j.getGenero().getIdgenero() != null
                && j.getPlataforma() != null && j.getPlataforma().getIdplataforma() != null
                && j.getEditora() != null && j.getEditora().getIdeditora() != null
                && j.getDistribuidora() != null && j.getDistribuidora().getIddistribuidora() != null;
    }

    private ResponseEntity<HashMap<String, Object>> responderError() {
        HashMap<String, Object> error = new LinkedHashMap<>();
        error.put("result", "error");
        error.put("msg", "parámetros incorrectos");
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HashMap<String, Object>> manejarJsonInvalido() {
        return responderError();
    }
}
