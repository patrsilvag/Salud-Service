package tareas.fullstack.saludservice.service;

import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
// Lógica de pacientes: maneja la lista y las validaciones.
@Service
public class PacienteService {

  private final PacienteRepository repo;


  public PacienteService(PacienteRepository repo) { this.repo = repo; }
  // Revisa si los datos básicos de un paciente son válidos
  public String validarDatos(String nombre, String email, Integer edad) {
    if (nombre == null || nombre.trim().isEmpty()) return "El nombre es obligatorio.";
    if (email == null || !email.contains("@")) return "Email inválido.";
    if (edad != null && (edad < 0 || edad > 120)) return "Edad fuera de rango (0-120).";
    return null;
  }
 // Devuelve todos los pacientes
  public List<Paciente> listar() { return repo.findAll(); }
// Busca un paciente por id
  public Optional<Paciente> buscar(Long id) { return repo.findById(id); }

  // Busca pacientes por nombre o email
  public List<Paciente> buscarPorNombreOEmail(String q) {
    if (q == null || q.isBlank()) return List.of();
    String term = q.toLowerCase(Locale.ROOT);
    return repo.findAll().stream()
        .filter(p -> (p.getNombre() != null && p.getNombre().toLowerCase(Locale.ROOT).contains(term)) ||
                     (p.getEmail() != null && p.getEmail().toLowerCase(Locale.ROOT).contains(term)))
        .collect(Collectors.toList());
  }
}
