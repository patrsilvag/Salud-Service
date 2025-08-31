package tareas.fullstack.saludservice.controller;

import tareas.fullstack.saludservice.model.Atencion;
import tareas.fullstack.saludservice.service.AtencionService;
import tareas.fullstack.saludservice.service.MedicoService;
import tareas.fullstack.saludservice.service.PacienteService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
// Controlador de atenciones médicas: endpoints para ver las consultas.
@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

  private final AtencionService service;
  private final PacienteService pacienteService;
  private final MedicoService medicoService;


  public AtencionController(AtencionService service, PacienteService pacienteService, MedicoService medicoService) {
    this.service = service;
    this.pacienteService = pacienteService;
    this.medicoService = medicoService;
  }
// Devuelve todas las atenciones guardadas en memoria
  @GetMapping("/list")
  public ResponseEntity<List<Atencion>> listar() {
    return ResponseEntity.ok(service.listar());
  }
// Busca una atención específica por id
  @GetMapping("/byId")
  public ResponseEntity<?> byId(@RequestParam("id") Long id) {
    Optional<Atencion> opt = service.buscar(id);
    return opt.<ResponseEntity<?>>map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.status(404).body(Map.of("error", "Atención no encontrada: id=" + id)));
  }
// Muestra las atenciones que tuvo un paciente en particular
  @GetMapping("/byPaciente")
  public ResponseEntity<?> byPaciente(@RequestParam("pacienteId") Long pacienteId) {
    if (pacienteService.buscar(pacienteId).isEmpty()) {
      return ResponseEntity.status(404).body(Map.of("error", "Paciente no encontrado: id=" + pacienteId));
    }
    return ResponseEntity.ok(service.porPaciente(pacienteId));
  }
// Muestra las atenciones que hizo un médico (si mantienes médico)
  @GetMapping("/byMedico")
  public ResponseEntity<?> byMedico(@RequestParam("medicoId") Long medicoId) {
    if (medicoService.buscarPorId(medicoId).isEmpty()) {
      return ResponseEntity.status(404).body(Map.of("error", "Médico no encontrado: id=" + medicoId));
    }
    return ResponseEntity.ok(service.porMedico(medicoId));
  }
 // Busca atenciones en un rango de fechas 
@GetMapping("/rangoFecha")
public ResponseEntity<?> rangoFecha(@RequestParam("desde") String desde,
                                     @RequestParam("hasta") String hasta) {
    
    // Convertir las cadenas a objetos de fecha, manejando los posibles errores
    LocalDate d1;
    LocalDate d2;
    try {
        d1 = LocalDate.parse(desde);
        d2 = LocalDate.parse(hasta);
    } catch (DateTimeParseException ex) {
        return ResponseEntity.badRequest().body(Map.of(
            "error", "Formato de fecha inválido. Usa YYYY-MM-DD",
            "ejemplo", "/api/atenciones/rangoFecha?desde=2025-09-01&hasta=2025-09-07"
        ));
    }
    
    List<Atencion> lista = service.porRangoFechas(desde, hasta);
    return ResponseEntity.ok(Map.of(
        "desde", d1.toString(),
        "hasta", d2.toString(),
        "total", lista.size(),
        "data", lista
    ));

}
}
