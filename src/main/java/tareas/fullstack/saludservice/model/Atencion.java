package tareas.fullstack.saludservice.model;
// Clase que representa una Atención médica (consulta o control)
public class Atencion {
  private Long id;
  private Long pacienteId;
  private Long medicoId;
  private String fechaHora; 
  private String motivo;
  private String indicaciones;

//Constructor vacío
  public Atencion() {}
// Constructor con parámetros: Permite crear una atención ya con todos sus datos cargados
  public Atencion(Long id, Long pacienteId, Long medicoId, String fechaHora, String motivo, String indicaciones) {
    this.id = id; this.pacienteId = pacienteId; this.medicoId = medicoId;
    this.fechaHora = fechaHora; this.motivo = motivo; this.indicaciones = indicaciones;
  }
// Getters y Setters: Métodos que permiten acceder (get) y modificar (set) los atributos privados de la clase.
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getPacienteId() { return pacienteId; }
  public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
  public Long getMedicoId() { return medicoId; }
  public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
  public String getFechaHora() { return fechaHora; }
  public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
  public String getMotivo() { return motivo; }
  public void setMotivo(String motivo) { this.motivo = motivo; }
  public String getIndicaciones() { return indicaciones; }
  public void setIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }

}
