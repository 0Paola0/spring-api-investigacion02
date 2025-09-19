package sv.edu.udb.spring_api_investigacion02.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.validation.constraints.*;

@Data
@Schema(description = "Datos para crear o actualizar un estudiante")
public class EstudianteRequest {
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre completo del estudiante", example = "Paola Calles")
    private String nombre;
    
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del email no es válido")
    @Schema(description = "Correo electrónico del estudiante", example = "paola.calles@email.com")
    private String email;
    
    @Min(value = 16, message = "La edad mínima es 16 años")
    @Max(value = 100, message = "La edad máxima es 100 años")
    @Schema(description = "Edad del estudiante", example = "22")
    private Integer edad;
    
    @Size(max = 50, message = "La carrera no puede exceder 50 caracteres")
    @Schema(description = "Carrera que estudia el estudiante", example = "Técnico en Ingeniería en Computación")
    private String carrera;
}
