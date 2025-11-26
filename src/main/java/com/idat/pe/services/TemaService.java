package com.idat.pe.services;

import com.idat.pe.dto.TemaDTO;
import com.idat.pe.entity.Curso;
import com.idat.pe.entity.Tema;
import com.idat.pe.exception.BusinessException;
import com.idat.pe.repository.CursoRepository;
import com.idat.pe.repository.TemaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TemaService {
    
    private final TemaRepository temaRepository;
    private final CursoRepository cursoRepository;
    
    // RF2.5 Registrar tema
    @Transactional
    public TemaDTO registrarTema(TemaDTO dto) {
        log.info("Registrando tema: {}", dto.getTitulo());
        
        Curso curso = cursoRepository.findById(dto.getCursoId())
                .orElseThrow(() -> new BusinessException("CURSO_NOT_FOUND", "Curso no encontrado"));
        
        // RNF2.V4 No permitir registrar temas si el curso está inactivo
        if (!curso.getActivo()) {
            log.warn("Intento de agregar tema a curso inactivo ID: {}", curso.getId());
            throw new BusinessException("CURSO_INACTIVO", "No se pueden agregar temas a un curso inactivo");
        }
        
        Tema tema = new Tema();
        tema.setTitulo(dto.getTitulo().trim());
        tema.setContenido(dto.getContenido());
        tema.setSecuencia(dto.getSecuencia());
        tema.setCurso(curso);
        tema.setActivo(true);
        
        Tema saved = temaRepository.save(tema);
        log.info("Tema registrado exitosamente con ID: {}", saved.getId());
        return convertToDTO(saved);
    }
    
    // RF2.6 Listar temas de un curso (SOLO ACTIVOS)
    @Transactional(readOnly = true)
    public List<TemaDTO> listarTemasPorCurso(Long cursoId) {
        log.info("Listando temas activos del curso ID: {}", cursoId);
        return temaRepository.findByCursoIdAndActivoTrueOrderBySecuenciaAsc(cursoId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // RF2.7 Editar tema
    @Transactional
    public TemaDTO editarTema(Long id, TemaDTO dto) {
        log.info("Editando tema ID: {}", id);
        
        Tema tema = temaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Tema no encontrado"));
        
        tema.setTitulo(dto.getTitulo().trim());
        tema.setContenido(dto.getContenido());
        tema.setSecuencia(dto.getSecuencia());
        
        Tema updated = temaRepository.save(tema);
        log.info("Tema actualizado exitosamente: {}", updated.getId());
        return convertToDTO(updated);
    }
    
    // Activar tema
    @Transactional
    public void activarTema(Long id) {
        log.info("Activando tema ID: {}", id);
        
        Tema tema = temaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Tema no encontrado"));
        
        tema.setActivo(true);
        temaRepository.save(tema);
        
        log.info("Tema activado: {}", id);
    }
    
    // Desactivar tema
    @Transactional
    public void desactivarTema(Long id) {
        log.info("Desactivando tema ID: {}", id);
        
        Tema tema = temaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Tema no encontrado"));
        
        tema.setActivo(false);
        temaRepository.save(tema);
        
        log.info("Tema desactivado: {}", id);
    }
    
    // RF2.8 Eliminar físicamente un tema
    @Transactional
    public void eliminarTema(Long id) {
        log.info("Eliminando tema ID: {}", id);
        
        Tema tema = temaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Tema no encontrado"));
        
        temaRepository.delete(tema);
        log.info("Tema eliminado: {}", id);
    }
    
    // RF2.9 Reordenar temas
    @Transactional
    public void reordenarTemas(Long cursoId, List<Long> idsOrdenados) {
        log.info("Reordenando temas del curso ID: {}", cursoId);
        
        List<Tema> temas = temaRepository.findByCursoIdOrderBySecuenciaAsc(cursoId);
        
        for (int i = 0; i < idsOrdenados.size(); i++) {
            Long temaId = idsOrdenados.get(i);
            Tema tema = temas.stream()
                    .filter(t -> t.getId().equals(temaId))
                    .findFirst()
                    .orElseThrow(() -> new BusinessException("NOT_FOUND", "Tema no encontrado"));
            
            tema.setSecuencia(i + 1);
        }
        
        temaRepository.saveAll(temas);
        log.info("Temas reordenados exitosamente");
    }
    
    @Transactional(readOnly = true)
    public TemaDTO obtenerPorId(Long id) {
        log.info("Obteniendo tema por ID: {}", id);
        Tema tema = temaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("NOT_FOUND", "Tema no encontrado"));
        return convertToDTO(tema);
    }
    
    private TemaDTO convertToDTO(Tema tema) {
        TemaDTO dto = new TemaDTO();
        dto.setId(tema.getId());
        dto.setTitulo(tema.getTitulo());
        dto.setContenido(tema.getContenido());
        dto.setSecuencia(tema.getSecuencia());
        dto.setCursoId(tema.getCurso().getId());
        dto.setCursoNombre(tema.getCurso().getNombre());
        dto.setActivo(tema.getActivo());
        return dto;
    }
}

