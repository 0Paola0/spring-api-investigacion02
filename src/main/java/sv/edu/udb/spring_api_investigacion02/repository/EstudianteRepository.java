package sv.edu.udb.spring_api_investigacion02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sv.edu.udb.spring_api_investigacion02.entity.Estudiante;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    
    Optional<Estudiante> findByEmail(String email);
    
    List<Estudiante> findByActivoTrue();
    
    List<Estudiante> findByCarrera(String carrera);
    
    List<Estudiante> findByNombreContainingIgnoreCase(String nombre);
}
