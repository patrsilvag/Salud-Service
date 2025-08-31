package tareas.fullstack.saludservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.saludservice.model.Medico;
import tareas.fullstack.saludservice.service.MedicoService;

import java.util.List;
// Controlador de medico: aquí están los endpoints para pedir info del medico.
@RestController
@RequestMapping("/api/medicos") // Ruta base
// Constructor que recibe el servicio
public class MedicoController {

    private final MedicoService service;

    public MedicoController(MedicoService service) {
        this.service = service;
    }
//devuelve la lista completa de médicos
    @GetMapping("/list")
    public ResponseEntity<List<Medico>> list() {
        return ResponseEntity.ok(service.listar());
    }

//devuelve un médico por su id, o error si no existe
    @GetMapping("/byId")
    public ResponseEntity<?> byId(@RequestParam Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body(
                new ErrorResponse("VALIDATION_ERROR", "El parámetro 'id' debe ser un número positivo.")
            );
        }
        // Si el id es válido, se busca en el servicio; si existe se devuelve, si no, 404 Not Found
        return service.buscarPorId(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Modelo simple de error JSON para 400, Clase interna usada para devolver errores en formato JSON
    static class ErrorResponse {
        public final String error;
        public final String message;

        ErrorResponse(String error, String message) {
            this.error = error;
            this.message = message;
        }
    }
}
