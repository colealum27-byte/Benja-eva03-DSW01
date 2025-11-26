package com.idat.pe.repository;

import com.idat.pe.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    
    boolean existsByNombreIgnoreCase(String nombre);
    
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
    
    List<Curso> findByNombreContainingIgnoreCase(String nombre);
    
    List<Curso> findByActivoTrue();
}