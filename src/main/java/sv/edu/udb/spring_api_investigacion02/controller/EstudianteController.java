package sv.edu.udb.spring_api_investigacion02.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.edu.udb.spring_api_investigacion02.dto.EstudianteRequest;
import sv.edu.udb.spring_api_investigacion02.dto.EstudianteResponse;
import sv.edu.udb.spring_api_investigacion02.dto.RespuestaApi;
import sv.edu.udb.spring_api_investigacion02.service.EstudianteService;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@Tag(name = "Gestión de Estudiantes", description = "API para administrar estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {
    
    @Autowired
    private EstudianteService estudianteService;
    
    @GetMapping
    @Operation(
        summary = "Obtener todos los estudiantes",
        description = "Retorna una lista de todos los estudiantes registrados en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de estudiantes obtenida exitosamente",
                content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = RespuestaApi.class)))
    })
    public ResponseEntity<RespuestaApi<List<EstudianteResponse>>> obtenerTodosLosEstudiantes() {
        try {
            List<EstudianteResponse> estudiantes = estudianteService.obtenerTodosLosEstudiantes();
            return ResponseEntity.ok(RespuestaApi.exito(estudiantes, "Estudiantes obtenidos exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al obtener los estudiantes: " + e.getMessage()));
        }
    }
    
    @GetMapping("/activos")
    @Operation(
        summary = "Obtener estudiantes activos",
        description = "Retorna una lista de todos los estudiantes que están activos"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de estudiantes activos obtenida exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<List<EstudianteResponse>>> obtenerEstudiantesActivos() {
        try {
            List<EstudianteResponse> estudiantes = estudianteService.obtenerEstudiantesActivos();
            return ResponseEntity.ok(RespuestaApi.exito(estudiantes, "Estudiantes activos obtenidos exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al obtener los estudiantes activos: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener estudiante por ID",
        description = "Retorna la información de un estudiante específico basado en su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estudiante encontrado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Estudiante no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<EstudianteResponse>> obtenerEstudiantePorId(
            @Parameter(description = "ID del estudiante a buscar", required = true, example = "1")
            @PathVariable Long id) {
        try {
            return estudianteService.obtenerEstudiantePorId(id)
                    .map(estudiante -> ResponseEntity.ok(RespuestaApi.exito(estudiante, "Estudiante encontrado")))
                    .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(RespuestaApi.error("Estudiante no encontrado con ID: " + id)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al obtener el estudiante: " + e.getMessage()));
        }
    }
    
    @GetMapping("/buscar")
    @Operation(
        summary = "Buscar estudiantes por nombre",
        description = "Busca estudiantes cuyo nombre contenga el texto especificado (búsqueda insensible a mayúsculas)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<List<EstudianteResponse>>> buscarEstudiantesPorNombre(
            @Parameter(description = "Texto a buscar en el nombre del estudiante", required = true, example = "Juan")
            @RequestParam String nombre) {
        try {
            List<EstudianteResponse> estudiantes = estudianteService.buscarEstudiantesPorNombre(nombre);
            return ResponseEntity.ok(RespuestaApi.exito(estudiantes, "Búsqueda realizada exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al buscar estudiantes: " + e.getMessage()));
        }
    }
    
    @GetMapping("/carrera/{carrera}")
    @Operation(
        summary = "Obtener estudiantes por carrera",
        description = "Retorna una lista de estudiantes que estudian una carrera específica"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estudiantes de la carrera obtenidos exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<List<EstudianteResponse>>> obtenerEstudiantesPorCarrera(
            @Parameter(description = "Nombre de la carrera", required = true, example = "Ingeniería en Sistemas")
            @PathVariable String carrera) {
        try {
            List<EstudianteResponse> estudiantes = estudianteService.obtenerEstudiantesPorCarrera(carrera);
            return ResponseEntity.ok(RespuestaApi.exito(estudiantes, "Estudiantes de la carrera obtenidos exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al obtener estudiantes por carrera: " + e.getMessage()));
        }
    }
    
    @PostMapping
    @Operation(
        summary = "Crear nuevo estudiante",
        description = "Registra un nuevo estudiante en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Estudiante creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "409", description = "Ya existe un estudiante con ese email"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<EstudianteResponse>> crearEstudiante(
            @Parameter(description = "Datos del estudiante a crear", required = true)
            @Valid @RequestBody EstudianteRequest request) {
        try {
            EstudianteResponse estudiante = estudianteService.crearEstudiante(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(RespuestaApi.exito(estudiante, "Estudiante creado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(RespuestaApi.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al crear el estudiante: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar estudiante",
        description = "Actualiza la información de un estudiante existente"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estudiante actualizado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Estudiante no encontrado"),
        @ApiResponse(responseCode = "409", description = "Ya existe otro estudiante con ese email"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<EstudianteResponse>> actualizarEstudiante(
            @Parameter(description = "ID del estudiante a actualizar", required = true, example = "1")
            @PathVariable Long id,
            @Parameter(description = "Nuevos datos del estudiante", required = true)
            @Valid @RequestBody EstudianteRequest request) {
        try {
            EstudianteResponse estudiante = estudianteService.actualizarEstudiante(id, request);
            return ResponseEntity.ok(RespuestaApi.exito(estudiante, "Estudiante actualizado exitosamente"));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("no encontrado")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(RespuestaApi.error(e.getMessage()));
            } else {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(RespuestaApi.error(e.getMessage()));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al actualizar el estudiante: " + e.getMessage()));
        }
    }
    
    @PatchMapping("/{id}/desactivar")
    @Operation(
        summary = "Desactivar estudiante",
        description = "Desactiva un estudiante (no lo elimina, solo lo marca como inactivo)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estudiante desactivado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Estudiante no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<String>> desactivarEstudiante(
            @Parameter(description = "ID del estudiante a desactivar", required = true, example = "1")
            @PathVariable Long id) {
        try {
            estudianteService.desactivarEstudiante(id);
            return ResponseEntity.ok(RespuestaApi.exito(null, "Estudiante desactivado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestaApi.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al desactivar el estudiante: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar estudiante",
        description = "Elimina permanentemente un estudiante del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estudiante eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Estudiante no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<RespuestaApi<String>> eliminarEstudiante(
            @Parameter(description = "ID del estudiante a eliminar", required = true, example = "1")
            @PathVariable Long id) {
        try {
            estudianteService.eliminarEstudiante(id);
            return ResponseEntity.ok(RespuestaApi.exito(null, "Estudiante eliminado exitosamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestaApi.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(RespuestaApi.error("Error al eliminar el estudiante: " + e.getMessage()));
        }
    }
}
