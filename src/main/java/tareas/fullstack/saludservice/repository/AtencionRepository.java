package tareas.fullstack.saludservice.repository;

import tareas.fullstack.saludservice.model.Atencion;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
// Repositorio en memoria: guarda los datos en un mapa, no en una base de datos.
@Repository
public class AtencionRepository {
  //"store" es un mapa donde la clave es el ID de la atención y el valor es el objeto Atencion.
  private final Map<Long, Atencion> store = new ConcurrentHashMap<>();
  private final AtomicLong seq = new AtomicLong(0);
//Constructor: al crear el repositorio, se cargan 8 atenciones de ejemplo en memoria.
  public AtencionRepository() {
    save(new Atencion(null, 1L, 1L, "2025-09-01T09:00", "Control general", "Paracetamol 500mg"));
    save(new Atencion(null, 2L, 2L, "2025-09-01T10:30", "Vacunación", "Reposo 24h"));
    save(new Atencion(null, 3L, 3L, "2025-09-02T11:00", "Chequeo cardiológico", "ECG de control"));
    save(new Atencion(null, 4L, 4L, "2025-09-03T15:00", "Consulta dermatológica", "Crema tópica"));
    save(new Atencion(null, 5L, 5L, "2025-09-04T09:30", "Dolor de rodilla", "Kinesiología 6 sesiones"));
    save(new Atencion(null, 6L, 6L, "2025-09-05T14:00", "Controles prenatales", "Ácido fólico"));
    save(new Atencion(null, 7L, 7L, "2025-09-06T08:30", "Migrañas", "Hidratación + descanso"));
    save(new Atencion(null, 8L, 8L, "2025-09-06T16:00", "Evaluación visual", "Lentes 1.5 dioptrías"));
  }
//Devuelve una lista con TODAS las atenciones guardadas en memoria
  public List<Atencion> findAll() { return new ArrayList<>(store.values()); }
// Busca una atención por su ID.
  public Optional<Atencion> findById(Long id) { return Optional.ofNullable(store.get(id)); }
//Guarda una atención en memoria
  public Atencion save(Atencion a) {
    if (a.getId() == null) a.setId(seq.incrementAndGet());
    store.put(a.getId(), a);
    return a;
  }
}
