package com.idat.pe.controller;

import com.idat.pe.dto.TemaDTO;
import com.idat.pe.services.TemaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class TemaController {
    
    private final TemaService temaService;
    
    @PostMapping
    public ResponseEntity<TemaDTO> registrarTema(@Valid @RequestBody TemaDTO dto) {
        log.info("POST /api/temas - Registrando tema: {}", dto.getTitulo());
        try {
            TemaDTO created = temaService.registrarTema(dto);
            log.info("✅ Tema creado exitosamente con ID: {}", created.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            log.error("❌ Error al crear tema: {}", e.getMessage());
            throw e;
        }
    }
    
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<TemaDTO>> listarPorCurso(@PathVariable Long cursoId) {
        log.info("GET /api/temas/curso/{} - Listando temas", cursoId);
        return ResponseEntity.ok(temaService.listarTemasPorCurso(cursoId));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TemaDTO> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/temas/{} - Obteniendo tema", id);
        return ResponseEntity.ok(temaService.obtenerPorId(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TemaDTO> editarTema(
            @PathVariable Long id,
            @Valid @RequestBody TemaDTO dto) {
        log.info("PUT /api/temas/{} - Editando tema", id);
        return ResponseEntity.ok(temaService.editarTema(id, dto));
    }
    
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activarTema(@PathVariable Long id) {
        log.info("PATCH /api/temas/{}/activar - Activando tema", id);
        temaService.activarTema(id);
        return ResponseEntity.ok().build();
    }
    
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivarTema(@PathVariable Long id) {
        log.info("PATCH /api/temas/{}/desactivar - Desactivando tema", id);
        temaService.desactivarTema(id);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTema(@PathVariable Long id) {
        log.info("DELETE /api/temas/{} - Eliminando tema", id);
        temaService.eliminarTema(id);
        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/curso/{cursoId}/reordenar")
    public ResponseEntity<Void> reordenarTemas(
            @PathVariable Long cursoId,
            @RequestBody List<Long> idsOrdenados) {
        log.info("PUT /api/temas/curso/{}/reordenar - Reordenando temas", cursoId);
        temaService.reordenarTemas(cursoId, idsOrdenados);
        return ResponseEntity.ok().build();
    }
}