package com.idat.pe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AcademiaApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(AcademiaApplication.class, args);
        System.out.println("\n===========================================");
        System.out.println("  SISTEMA ACADEMIA - CURSOS Y TEMAS");
        System.out.println("  Aplicación iniciada correctamente");
        System.out.println("  URL: http://localhost:8081");
        System.out.println("===========================================\n");
    }
}