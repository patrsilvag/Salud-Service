package tareas.fullstack.saludservice.repository;

import tareas.fullstack.saludservice.model.Medico;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
// Repositorio en memoria: guarda los datos en un mapa, no en una base de datos.
@Repository
public class MedicoRepository {
  // Mapa que actúa como "tabla" de medico
  private final Map<Long, Medico> store = new ConcurrentHashMap<>();
  private final AtomicLong seq = new AtomicLong(0);

  public MedicoRepository() {
    save(new Medico(null, "Dr. Ignacio Silva", "Medicina General", "ignacio.silva@clinic.cl"));
    save(new Medico(null, "Dra. Paula Ríos", "Pediatría", "paula.rios@clinic.cl"));
    save(new Medico(null, "Dr. Martín López", "Cardiología", "martin.lopez@clinic.cl"));
    save(new Medico(null, "Dra. Sofía Navarro", "Dermatología", "sofia.navarro@clinic.cl"));
    save(new Medico(null, "Dr. Tomás Vera", "Traumatología", "tomas.vera@clinic.cl"));
    save(new Medico(null, "Dra. Camila Rey", "Ginecología", "camila.rey@clinic.cl"));
    save(new Medico(null, "Dr. Pedro Alarcón", "Neurología", "pedro.alarcon@clinic.cl"));
    save(new Medico(null, "Dra. Valentina Sáez", "Oftalmología", "valentina.saez@clinic.cl"));
  }
  // Devuelve todos los medicos
  public List<Medico> findAll() { return new ArrayList<>(store.values()); }
  // Busca un medico por id
  public Optional<Medico> findById(Long id) { return Optional.ofNullable(store.get(id)); }
  // Guarda un medico para poblar datos en el constructor (semilla en memoria)
  private Medico save(Medico m) {
    if (m.getId() == null) m.setId(seq.incrementAndGet());
    store.put(m.getId(), m);
    return m;
  }
}
