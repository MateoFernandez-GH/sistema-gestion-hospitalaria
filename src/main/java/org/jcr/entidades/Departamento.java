/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jcr.enums.EspecialidadMedica;

/**
 *
 * @author Mateo
 */
public class Departamento {
    
    private String nombre;
    private EspecialidadMedica especialidad; 
    private Hospital hospital;
    private List<Medico> medicos; 
    private List<Sala> salas ;

    public Departamento(String nombre, EspecialidadMedica especialidad) {
        this.nombre = Validaciones.textoObligatorio( nombre, "El nombre del departamento no puede estar vacío." );

        Validaciones.noNulo( especialidad, "La especialidad no puede ser nula.");
        this.especialidad = especialidad; 
        
        this.hospital = null; 
        this.medicos = new ArrayList<>(); 
        this.salas = new ArrayList<>();
    }   

    // Relacion BIDIRECCIONAL con Hospital
    public void setHospital(Hospital hospital) {
        if (this.hospital == hospital) {
            return;
        }

        if (this.hospital != null) {
            this.hospital.quitarDepartamento(this);
        }

        this.hospital = hospital;

        if (hospital != null) {
            hospital.incorporarDepartamento(this);
        }
    }
    
    
    // metodos de agregacion 
    
    public void agregarMedico(Medico medico) { 
        
        Validaciones.noNulo(medico, "El medico no puede ser nulo.");
        
        if ( medico.getEspecialidad() != this.especialidad ) {
            throw new IllegalArgumentException(
                "La especialidad del médico no coincide con la del departamento."
            );
        }
        
        medico.setDepartamento(this);
        
    }
    
    public Sala crearSala(String numero, String tipo) { 
        Sala sala = new Sala(numero, tipo, this); 
        
        this.salas.add(sala);
        return sala;    
    }
    
    
    // Métodos auxiliares de acceso de paquete en Departamento
    void quitarMedico(Medico medico) {
        medicos.remove(medico);
    }

    void incorporarMedico(Medico medico) {
        if (!medicos.contains(medico)) {
            medicos.add(medico);
        }
    }
    

    
    // getters 
    
    public List<Medico> getMedicos() { 
        return Collections.unmodifiableList(medicos);
    }

    public List<Sala> getSalas() { 
        return Collections.unmodifiableList(salas);
    }

    public EspecialidadMedica getEspecialidad() {
        return especialidad;
    }

    public Hospital getHospital() {
        return hospital;
    }

    
    
    // Lista interna de medicos - uso interno entre clases del mismo paquete (entidades)
    
    List<Medico> getInternalMedicos() { 
        return medicos;
    }
    


}
