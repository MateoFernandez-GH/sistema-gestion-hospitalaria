/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jcr.enums.EspecialidadMedica;
import org.jcr.enums.TipoSangre;

/**
 *
 * @author Mateo
 */
public class Medico extends Persona{
    private Matricula matricula; 
    private EspecialidadMedica especialidad ;
    private Departamento departamento; 
    private List<Cita> citas; 

    
    public Medico(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre, String numeroMatricula, EspecialidadMedica especialidad) {
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.matricula = new Matricula(numeroMatricula) ;
        Validaciones.noNulo(especialidad, "La especialidad del medico no puede se nula."); // Valida el resultado, pero no RETORNA ( es void )
        this.especialidad = especialidad; 
        this.citas = new ArrayList<>(); 
    }

    // Getters
     
    public Matricula getMatricula() {
        return matricula;
    }

    public EspecialidadMedica getEspecialidad() {
        return especialidad;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    // Setter 
    public void setDepartamento(Departamento departamento) {

        if (this.departamento == departamento) {
            return;
        }

        if ( departamento != null && (departamento.getEspecialidad() != this.especialidad) ) {
            throw new IllegalArgumentException(
                "La especialidad del médico no coincide con la del departamento."
            );
        }
        
        // Si ya pertenece a un departamento, lo desvinculamos.
        if (this.departamento != null) {
            this.departamento.quitarMedico(this);
        }
        
        // Actualizamos la referencia del médico.
        this.departamento = departamento;

        if (departamento != null) {
            departamento.incorporarMedico(this);
        }
    }
    
    
    public void addCita ( Cita cita ) { 
        Validaciones.noNulo(cita, "La cita no puede ser nula.");
        
        this.citas.add(cita); 
    }
    
    
    public List<Cita> getCitas() { 
        return Collections.unmodifiableList(citas);
    }
    
   
    
    
    
    
}
