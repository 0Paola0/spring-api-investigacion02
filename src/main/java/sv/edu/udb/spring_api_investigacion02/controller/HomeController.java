package sv.edu.udb.spring_api_investigacion02.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Tag(name = "Información General", description = "Endpoints de información general de la API")
public class HomeController {

    @GetMapping("/info")
    @Operation(
        summary = "Información de la API",
        description = "Retorna información general sobre la API de gestión de estudiantes"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Información obtenida exitosamente")
    })
    public Map<String, Object> obtenerInformacion() {
        Map<String, Object> info = new HashMap<>();
        info.put("nombre", "API de Gestión de Estudiantes");
        info.put("version", "1.0.0");
        info.put("descripcion", "API REST para la gestión de estudiantes desarrollada con Spring Boot");
        info.put("tecnologias", new String[]{"Spring Boot", "Spring Data JPA", "H2 Database", "OpenAPI 3", "Swagger UI"});
        info.put("endpoints", Map.of(
            "swagger-ui", "/swagger-ui.html",
            "api-docs", "/api-docs",
            "h2-console", "/h2-console",
            "estudiantes", "/api/estudiantes"
        ));
        return info;
    }

    @GetMapping("/saludo")
    @Operation(
        summary = "Saludo",
        description = "Endpoint de prueba que retorna un saludo"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Saludo enviado exitosamente")
    })
    public Map<String, String> saludar() {
        Map<String, String> saludo = new HashMap<>();
        saludo.put("mensaje", "¡Bienvenido a la API de Gestión de Estudiantes!");
        saludo.put("estado", "API funcionando correctamente");
        return saludo;
    }
}
