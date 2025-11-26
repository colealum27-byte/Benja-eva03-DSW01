package com.idat.pe.services;

import com.idat.pe.dto.CursoDTO;
import com.idat.pe.entity.Curso;
import com.idat.pe.exception.BusinessException;
import com.idat.pe.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CursoService {
    
    private final CursoRepository cursoRepository;
    
    // RF2.1 Registrar curso
    @Transactional
    public CursoDTO registrarCurso(CursoDTO dto) {
        log.info("Registrando curso: {}", dto.getNombre());
        
        // RNF2.V1 Validar nombre no vacío
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            log.warn("Intento de registrar curso con nombre vacío");
            throw new BusinessException("NOMBRE_VACIO", "El nombre del curso es obligatorio");
        }
        
        // RNF2.V1 Validar nombre único
        if (cursoRepository.existsByNombreIgnoreCase(dto.getNombre().trim())) {
            log.warn("Intento de registrar curso con nombre duplicado: {}", dto.getNombre());
            throw new BusinessException("NOMBRE_DUPLICADO", "Ya existe un curso con ese nombre");
        }
        
        Curso curso = new Curso();
        curso.setNombre(dto.getNombre().trim());
        curso.setDescripcion(dto.getDescripcion());
        curso.setActivo(dto.getActivo() != null ? dto.getActivo() : true);
        
        Curso saved = cursoRepository.save(curso);
        log.info("Curso registrado exitosamente con ID: {}", saved.getId());
        return convertToDTO(saved);
    }
    
    // RF2.2 Listar todos los cursos
    @Transactional(readOnly = true)
    public List<CursoDTO> listarTodos() {
        log.info("Listando todos los cursos");
        return cursoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // RF2.10 Buscar cursos por nombre
    @Transactional(readOnly = true)
    public List<CursoDTO> buscarPorNombre(String nombre) {
        log.info("Buscando cursos por nombre: {}", nombre);
        return cursoRepository.findByNombreContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // RF2.3 Editar curso
    @Transactional
    public CursoDTO editarCurso(Long id, CursoDTO dto) {
        log.info("Editando curso ID: {}", id);
        
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Curso no encontrado"));
        
        // Validar nombre no vacío
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            log.warn("Intento de editar curso con nombre vacío");
            throw new BusinessException("NOMBRE_VACIO", "El nombre del curso es obligatorio");
        }
        
        // RNF2.V1 Validar nombre único (excepto el mismo curso)
        if (cursoRepository.existsByNombreIgnoreCaseAndIdNot(dto.getNombre().trim(), id)) {
            log.warn("Intento de editar curso con nombre duplicado: {}", dto.getNombre());
            throw new BusinessException("NOMBRE_DUPLICADO", "Ya existe otro curso con ese nombre");
        }
        
        curso.setNombre(dto.getNombre().trim());
        curso.setDescripcion(dto.getDescripcion());
        if (dto.getActivo() != null) {
            curso.setActivo(dto.getActivo());
        }
        
        Curso updated = cursoRepository.save(curso);
        log.info("Curso actualizado exitosamente: {}", updated.getId());
        return convertToDTO(updated);
    }
    
    // Activar curso
    @Transactional
    public void activarCurso(Long id) {
        log.info("Activando curso ID: {}", id);
        
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Curso no encontrado"));
        
        curso.setActivo(true);
        cursoRepository.save(curso);
        
        log.info("Curso activado: {}", id);
    }
    
    // Desactivar curso
    @Transactional
    public void desactivarCurso(Long id) {
        log.info("Desactivando curso ID: {}", id);
        
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Curso no encontrado"));
        
        curso.setActivo(false);
        cursoRepository.save(curso);
        
        log.info("Curso desactivado: {}", id);
    }
    
    // RF2.4 Eliminar físicamente un curso
    @Transactional
    public void eliminarCurso(Long id) {
        log.info("Eliminando curso ID: {}", id);
        
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Curso no encontrado"));
        
        // Validar que no tenga temas ACTIVOS
        long temasActivos = curso.getTemas() != null ? 
            curso.getTemas().stream().filter(t -> t.getActivo()).count() : 0;
            
        if (temasActivos > 0) {
            throw new BusinessException("TIENE_TEMAS", "No se puede eliminar un curso que tiene temas activos asociados");
        }
        
        cursoRepository.delete(curso);
        log.info("Curso eliminado: {}", id);
    }
    
    @Transactional(readOnly = true)
    public CursoDTO obtenerPorId(Long id) {
        log.info("Obteniendo curso por ID: {}", id);
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Curso no encontrado"));
        return convertToDTO(curso);
    }
    
    @Transactional(readOnly = true)
    public List<CursoDTO> listarActivos() {
        log.info("Listando cursos activos");
        List<CursoDTO> activos = cursoRepository.findByActivoTrue().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        log.info("Cursos activos encontrados: {}", activos.size());
        return activos;
    }
    
    private CursoDTO convertToDTO(Curso curso) {
        CursoDTO dto = new CursoDTO();
        dto.setId(curso.getId());
        dto.setNombre(curso.getNombre());
        dto.setDescripcion(curso.getDescripcion());
        dto.setActivo(curso.getActivo());
        // Contar SOLO temas activos
        dto.setCantidadTemas(curso.getTemas() != null ? 
            (int) curso.getTemas().stream().filter(t -> t.getActivo()).count() : 0);
        return dto;
    }
}