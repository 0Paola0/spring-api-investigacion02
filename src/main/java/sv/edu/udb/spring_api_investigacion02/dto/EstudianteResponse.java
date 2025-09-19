package sv.edu.udb.spring_api_investigacion02.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import sv.edu.udb.spring_api_investigacion02.entity.Estudiante;

import java.time.LocalDateTime;

@Data
@Schema(description = "Información de un estudiante")
public class EstudianteResponse {
    
    @Schema(description = "Identificador único del estudiante", example = "1")
    private Long id;
    
    @Schema(description = "Nombre completo del estudiante", example = "Paola Calles")
    private String nombre;
    
    @Schema(description = "Correo electrónico del estudiante", example = "paola.calles@email.com")
    private String email;
    
    @Schema(description = "Edad del estudiante", example = "22")
    private Integer edad;
    
    @Schema(description = "Carrera que estudia el estudiante", example = "Técnico en Ingeniería en Computación")
    private String carrera;
    
    @Schema(description = "Estado activo del estudiante", example = "true")
    private Boolean activo;
    
    @Schema(description = "Fecha de registro del estudiante")
    private LocalDateTime fechaRegistro;
    
    public static EstudianteResponse fromEntity(Estudiante estudiante) {
        EstudianteResponse response = new EstudianteResponse();
        response.setId(estudiante.getId());
        response.setNombre(estudiante.getNombre());
        response.setEmail(estudiante.getEmail());
        response.setEdad(estudiante.getEdad());
        response.setCarrera(estudiante.getCarrera());
        response.setActivo(estudiante.getActivo());
        response.setFechaRegistro(LocalDateTime.now());
        return response;
    }
}
