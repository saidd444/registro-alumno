/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.umg.registroalumno.Repository;

import com.umg.registroalumno.model.Alumno;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Omega
 */
@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {

    List<Alumno> findAll();

    List<Alumno> findByCarrera(String carrera);

}
