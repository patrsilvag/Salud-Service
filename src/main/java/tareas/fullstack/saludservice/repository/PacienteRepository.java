package tareas.fullstack.saludservice.repository;

import tareas.fullstack.saludservice.model.Paciente;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Repositorio en memoria: guarda los datos en un mapa, no en una base de datos.
@Repository
public class PacienteRepository {
  // Mapa que actúa como "tabla" de pacientes
  private final Map<Long, Paciente> store = new ConcurrentHashMap<>();
  private final AtomicLong seq = new AtomicLong(0);

  public PacienteRepository() {
    save(new Paciente(null, "Ana Pérez", "ana.perez@mail.com", 25));
    save(new Paciente(null, "Bruno Torres", "bruno.torres@mail.com", 31));
    save(new Paciente(null, "Carla Díaz", "carla.diaz@mail.com", 28));
    save(new Paciente(null, "Diego Soto", "diego.soto@mail.com", 36));
    save(new Paciente(null, "Elena Rojas", "elena.rojas@mail.com", 22));
    save(new Paciente(null, "Felipe Vidal", "felipe.vidal@mail.com", 41));
    save(new Paciente(null, "Gabriela Ruiz", "gabriela.ruiz@mail.com", 33));
    save(new Paciente(null, "Héctor Mora", "hector.mora@mail.com", 27));
  }
  // Devuelve todos los pacientes
  public List<Paciente> findAll() { return new ArrayList<>(store.values()); }
  // Busca un paciente por id
  public Optional<Paciente> findById(Long id) { return Optional.ofNullable(store.get(id)); }
  // Guarda un paciente (le asigna id si no tiene)
  public Paciente save(Paciente p) {
    if (p.getId() == null) p.setId(seq.incrementAndGet());
    store.put(p.getId(), p);
    return p;
  }
}
