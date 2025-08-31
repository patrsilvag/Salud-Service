package tareas.fullstack.saludservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
// Controlador simple que muestra un mensaje de bienvenida y lista de endpoints
@RestController
public class HomeController {
   // Cuando abres http://localhost:8081/, devuelve un JSON con info del servicio
  @GetMapping("/")
  public Map<String, Object> index() {
    return Map.of(
        "name", "salud-service (read-only)",
        "description", "Solo GET, JSON, en memoria, 8 registros por entidad",
        "endpoints", List.of(
            "/api/pacientes/list",
            "/api/pacientes/byId?id=1",
            "/api/pacientes/search?nombre=ana",
            "/api/pacientes/historial?id=1",
            "/api/pacientes/validar?nombre=Ana&email=ana@mail.com&edad=30",
            "/api/medicos/list",
            "/api/medicos/byId?id=1",
            "/api/atenciones/list",
            "/api/atenciones/byId?id=1",
            "/api/atenciones/byPaciente?pacienteId=1",
            "/api/atenciones/byMedico?medicoId=1",
            "/api/atenciones/rangoFecha?desde=2025-09-01&hasta=2025-09-07"
        )
    );
  }
}
