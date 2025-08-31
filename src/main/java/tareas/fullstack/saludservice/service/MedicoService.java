package tareas.fullstack.saludservice.service;

import org.springframework.stereotype.Service;
import tareas.fullstack.saludservice.model.Medico;
import tareas.fullstack.saludservice.repository.MedicoRepository;

import java.util.List;
import java.util.Optional;
// Un servicio, con la lógica relacionada con los médicos.
@Service
public class MedicoService {
//Aquí guardamos el repositorio de médicos.
    private final MedicoRepository repository;
//El constructor recibe el repositorio de médicos como parámetro.
    public MedicoService(MedicoRepository repository) {
        this.repository = repository;
    }
//Este método devuelve la lista completa de médicos.
    public List<Medico> listar() {
        return repository.findAll();
    }
// Este método sirve para buscar un médico por su "id".
    public Optional<Medico> buscarPorId(Long id) {
        if (id == null || id <= 0) return Optional.empty();
        return repository.findById(id);
    }
}
