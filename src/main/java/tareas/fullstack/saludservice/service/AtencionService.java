package tareas.fullstack.saludservice.service;

import tareas.fullstack.saludservice.model.Atencion;
import tareas.fullstack.saludservice.repository.AtencionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
// Lógica de atenciones: maneja las consultas médicas.
@Service
public class AtencionService {

  private final AtencionRepository repo;

  
  public AtencionService(AtencionRepository repo) { this.repo = repo; }
// Devuelve todas las atenciones
  public List<Atencion> listar() {
    return repo.findAll().stream()
        .sorted(Comparator.comparing(Atencion::getFechaHora))
        .collect(Collectors.toList());
  }

   // Busca una atención por id
  public Optional<Atencion> buscar(Long id) { return repo.findById(id); }

  public List<Atencion> porPaciente(Long pacienteId) {
    return repo.findAll().stream()
        .filter(a -> a.getPacienteId() != null && a.getPacienteId().equals(pacienteId))
        .sorted(Comparator.comparing(Atencion::getFechaHora))
        .collect(Collectors.toList());
  }

   // Devuelve las atenciones de un paciente
  public List<Atencion> porMedico(Long medicoId) {
    return repo.findAll().stream()
        .filter(a -> a.getMedicoId() != null && a.getMedicoId().equals(medicoId))
        .sorted(Comparator.comparing(Atencion::getFechaHora))
        .collect(Collectors.toList());
  }

// Busca atenciones dentro de un rango de fechas
public List<Atencion> porRangoFechas(String desde, String hasta) {
    LocalDate d1;
    LocalDate d2;
    try {
        d1 = LocalDate.parse(desde);
        d2 = LocalDate.parse(hasta);
    } catch (DateTimeParseException ex) {
        // En caso de que el formato de fecha sea inválido, retorna una lista vacía.
        return List.of();
    }
    
    LocalDateTime start = d1.atStartOfDay();
    LocalDateTime end = d2.plusDays(1).atStartOfDay(); // inclusivo
    
    return repo.findAll().stream()
        .filter(a -> {
            LocalDateTime t;
            try {
                t = LocalDateTime.parse(a.getFechaHora());
            } catch (DateTimeParseException ex) {
                // Si la fecha  es inválida, se omite.
                return false;
            }
            return !t.isBefore(start) && t.isBefore(end);
        })
        .sorted(Comparator.comparing(Atencion::getFechaHora))
        .collect(Collectors.toList());
}
}
