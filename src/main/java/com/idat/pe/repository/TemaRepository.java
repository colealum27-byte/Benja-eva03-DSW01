package com.idat.pe.repository;

import com.idat.pe.entity.Tema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TemaRepository extends JpaRepository<Tema, Long> {
    
    List<Tema> findByCursoIdOrderBySecuenciaAsc(Long cursoId);
    
    List<Tema> findByCursoIdAndActivoTrueOrderBySecuenciaAsc(Long cursoId);
    
    boolean existsByCursoIdAndSecuencia(Long cursoId, Integer secuencia);
}