package tareas.fullstack.saludservice.controller;

import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.service.PacienteService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Controlador de pacientes: endpoints para información de pacientes.
 * Endpoints expuestos:
 *  - GET /api/pacientes/list            -> lista todos los pacientes
 *  - GET /api/pacientes/byId?id=...     -> obtiene paciente por ID
 *  - GET /api/pacientes/search?q=...    -> busca por nombre/email (contiene, case-insensitive)
 *  - GET /api/pacientes/validar         -> valida datos básicos (nombre/email/edad)
  */
@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

  private final PacienteService service;

  public PacienteController(PacienteService service) {
    this.service = service;
  }

  // Devuelve la lista completa de pacientes
  @GetMapping("/list")
  public ResponseEntity<List<Paciente>> listar() {
    return ResponseEntity.ok(service.listar());
  }

  // Busca un paciente por su id (si no existe, responde 404)
  @GetMapping("/byId")
  public ResponseEntity<?> byId(@RequestParam("id") Long id) {
    Optional<Paciente> opt = service.buscar(id);
    if (opt.isEmpty()) {
      return ResponseEntity.status(404).body(Map.of("error", "Paciente no encontrado: id=" + id));
    }
    return ResponseEntity.ok(opt.get());
  }

  // Búsqueda por nombre o email (contiene, case-insensitive)
  @GetMapping("/search")
  public ResponseEntity<List<Paciente>> search(@RequestParam("q") String q) {
    return ResponseEntity.ok(service.buscarPorNombreOEmail(q));
  }

  // Revisa si los datos de un paciente están bien escritos (nombre, email, edad)
  @GetMapping("/validar")
  public ResponseEntity<?> validar(
      @RequestParam(value = "nombre", required = false) String nombre,
      @RequestParam(value = "email", required = false) String email,
      @RequestParam(value = "edad", required = false) Integer edad
  ) {
    String err = service.validarDatos(nombre, email, edad);
    if (err != null) {
      return ResponseEntity.badRequest().body(Map.of("valido", false, "error", err));
    }
    return ResponseEntity.ok(Map.of("valido", true));
  }
}
