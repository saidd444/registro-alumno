/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.umg.registroalumno;

import com.google.gson.Gson;
import com.umg.registroalumno.Repository.AlumnoRepository;
import com.umg.registroalumno.model.Alumno;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 *
 * @author Omega
 */
@SpringBootTest
@ActiveProfiles("test")
public class AlumnoRepositoryTest {
    
    @Autowired(required = true)
    AlumnoRepository alumnoRepository;
    
    List<Alumno> alumnos= new ArrayList();
    
    @Test
    void probar() {
        
        Alumno alumno = new Alumno();
        
        alumno.setNombres("Test2-19-04");
        alumno.setApellidos("Prueba");
        alumno.setCarrera("Ingenieria en Sistemas");
        alumno.setCorreo("test20-04@gmail.com");
        alumno.setActivo(true);
        alumno.setCodigo("Test26");
        
        alumnoRepository.saveAndFlush(alumno);
        
        Gson gson = new Gson();
        
        alumnos= alumnoRepository.findByCarrera("Ingeniera");
        
        System.out.println("Los alumnos que estudian en Ingenieria son los siguientes:" + gson.toJson(alumnos));
        
    }
    
}
