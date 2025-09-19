package sv.edu.udb.spring_api_investigacion02.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta estándar de la API")
public class RespuestaApi<T> {
    
    @Schema(description = "Indica si la operación fue exitosa", example = "true")
    private boolean exito;
    
    @Schema(description = "Mensaje descriptivo de la operación", example = "Operación realizada con éxito")
    private String mensaje;
    
    @Schema(description = "Datos de respuesta")
    private T datos;
    
    public static <T> RespuestaApi<T> exito(T datos, String mensaje) {
        return new RespuestaApi<>(true, mensaje, datos);
    }
    
    public static <T> RespuestaApi<T> error(String mensaje) {
        return new RespuestaApi<>(false, mensaje, null);
    }
}
