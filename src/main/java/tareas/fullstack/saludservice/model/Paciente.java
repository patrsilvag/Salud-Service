package tareas.fullstack.saludservice.model;
// Clase simple que representa un Paciente con sus datos básicos.
public class Paciente {
  private Long id;
  private String nombre;
  private String email;
  private Integer edad;
//Constructor vacío
  public Paciente() {}
//Constructor con parámetros: permite crear un paciente ya con todos sus datos
  public Paciente(Long id, String nombre, String email, Integer edad) {
    this.id = id; this.nombre = nombre; this.email = email; this.edad = edad;
  }
//Métodos getter y setter:
// Se usan para acceder y modificar los atributos privados del paciente.
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public Integer getEdad() { return edad; }
  public void setEdad(Integer edad) { this.edad = edad; }
}
