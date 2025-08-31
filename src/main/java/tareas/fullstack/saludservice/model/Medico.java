package tareas.fullstack.saludservice.model;
// Clase que representa a un Médico 
public class Medico {
  private Long id;
  private String nombre;
  private String especialidad;
  private String email;
//Constructor vacío
  public Medico() {}
//Constructor con parámetros: Permite crear un médico ya con todos sus datos definidos.
  public Medico(Long id, String nombre, String especialidad, String email) {
    this.id = id; this.nombre = nombre; this.especialidad = especialidad; this.email = email;
  }
//Métodos getter y setter:
// Son los que permiten acceder y modificar de forma controlada los atributos privados de la clase.
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getEspecialidad() { return especialidad; }
  public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
}
