package sv.edu.udb.spring_api_investigacion02.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sv.edu.udb.spring_api_investigacion02.dto.EstudianteRequest;
import sv.edu.udb.spring_api_investigacion02.dto.EstudianteResponse;
import sv.edu.udb.spring_api_investigacion02.entity.Estudiante;
import sv.edu.udb.spring_api_investigacion02.repository.EstudianteRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstudianteService {
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    
    public List<EstudianteResponse> obtenerTodosLosEstudiantes() {
        return estudianteRepository.findAll()
                .stream()
                .map(EstudianteResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<EstudianteResponse> obtenerEstudiantesActivos() {
        return estudianteRepository.findByActivoTrue()
                .stream()
                .map(EstudianteResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public Optional<EstudianteResponse> obtenerEstudiantePorId(Long id) {
        return estudianteRepository.findById(id)
                .map(EstudianteResponse::fromEntity);
    }
    
    public List<EstudianteResponse> buscarEstudiantesPorNombre(String nombre) {
        return estudianteRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(EstudianteResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<EstudianteResponse> obtenerEstudiantesPorCarrera(String carrera) {
        return estudianteRepository.findByCarrera(carrera)
                .stream()
                .map(EstudianteResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public EstudianteResponse crearEstudiante(EstudianteRequest request) {
        if (estudianteRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Ya existe un estudiante con el email: " + request.getEmail());
        }
        
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(request.getNombre());
        estudiante.setEmail(request.getEmail());
        estudiante.setEdad(request.getEdad());
        estudiante.setCarrera(request.getCarrera());
        estudiante.setActivo(true);
        
        Estudiante savedEstudiante = estudianteRepository.save(estudiante);
        return EstudianteResponse.fromEntity(savedEstudiante);
    }
    
    public EstudianteResponse actualizarEstudiante(Long id, EstudianteRequest request) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        
        Optional<Estudiante> existingStudent = estudianteRepository.findByEmail(request.getEmail());
        if (existingStudent.isPresent() && !existingStudent.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe otro estudiante con el email: " + request.getEmail());
        }
        
        estudiante.setNombre(request.getNombre());
        estudiante.setEmail(request.getEmail());
        estudiante.setEdad(request.getEdad());
        estudiante.setCarrera(request.getCarrera());
        
        Estudiante updatedEstudiante = estudianteRepository.save(estudiante);
        return EstudianteResponse.fromEntity(updatedEstudiante);
    }
    
    public void desactivarEstudiante(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        
        estudiante.setActivo(false);
        estudianteRepository.save(estudiante);
    }
    
    public void eliminarEstudiante(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante no encontrado con ID: " + id);
        }
        estudianteRepository.deleteById(id);
    }
}
