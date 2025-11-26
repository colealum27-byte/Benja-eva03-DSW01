package com.idat.pe.controller;

import com.idat.pe.dto.CursoDTO;
import com.idat.pe.services.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class CursoController {
    
    private final CursoService cursoService;
    
    @PostMapping
    public ResponseEntity<CursoDTO> registrarCurso(@Valid @RequestBody CursoDTO dto) {
        log.info("POST /api/cursos - Registrando curso: {}", dto.getNombre());
        try {
            CursoDTO created = cursoService.registrarCurso(dto);
            log.info("✅ Curso creado exitosamente con ID: {}", created.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            log.error("❌ Error al crear curso: {}", e.getMessage(), e);
            throw e;
        }
    }
    
    @GetMapping
    public ResponseEntity<List<CursoDTO>> listarTodos() {
        log.info("GET /api/cursos - Listando todos los cursos");
        List<CursoDTO> cursos = cursoService.listarTodos();
        log.info("📚 Cursos encontrados: {}", cursos.size());
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/activos")
    public ResponseEntity<List<CursoDTO>> listarActivos() {
        log.info("GET /api/cursos/activos - Listando cursos activos");
        List<CursoDTO> cursos = cursoService.listarActivos();
        log.info("✅ Cursos activos encontrados: {}", cursos.size());
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CursoDTO> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/cursos/{} - Obteniendo curso", id);
        return ResponseEntity.ok(cursoService.obtenerPorId(id));
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<CursoDTO>> buscarPorNombre(@RequestParam String nombre) {
        log.info("GET /api/cursos/buscar?nombre={}", nombre);
        return ResponseEntity.ok(cursoService.buscarPorNombre(nombre));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CursoDTO> editarCurso(
            @PathVariable Long id,
            @Valid @RequestBody CursoDTO dto) {
        log.info("PUT /api/cursos/{} - Editando curso", id);
        return ResponseEntity.ok(cursoService.editarCurso(id, dto));
    }
    
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activarCurso(@PathVariable Long id) {
        log.info("PATCH /api/cursos/{}/activar - Activando curso", id);
        cursoService.activarCurso(id);
        return ResponseEntity.ok().build();
    }
    
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivarCurso(@PathVariable Long id) {
        log.info("PATCH /api/cursos/{}/desactivar - Desactivando curso", id);
        cursoService.desactivarCurso(id);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(@PathVariable Long id) {
        log.info("DELETE /api/cursos/{} - Eliminando curso", id);
        cursoService.eliminarCurso(id);
        return ResponseEntity.noContent().build();
    }
}