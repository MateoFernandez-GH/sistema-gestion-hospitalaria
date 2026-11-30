/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import org.jcr.enums.TipoSangre;

/**
 *
 * @author Mateo
 */
public class Paciente extends Persona{
    private HistoriaClinica historiaClinica ; 
    private String telefono; 
    private String direccion; 
    private Hospital hospital; 
    private List<Cita> citas; 

    public Paciente(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre, String telefono, String direccion) {
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.telefono = Validaciones.textoObligatorio(telefono, "El telefono del paciente no puede estar vacio."); 
        this.direccion = Validaciones.textoObligatorio(direccion, "La direccion del paciente no puede estar vacia."); 
        this.citas = new ArrayList<>(); 
        this.historiaClinica = new HistoriaClinica(this);
    }

    //Getters 
    
    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public Hospital getHospital() {
        return hospital;
    }

    // Setter 
    
    public void setHospital(Hospital hospital) {
        if (this.hospital == hospital) {
        return;
        }

        if (this.hospital != null) {
            this.hospital.quitarPaciente(this); // Desvinculamos el hospital previamente asignado.
        }

        // Asinamos el nuevo hospital pasado como argumento.
        this.hospital = hospital;

        if (hospital != null) {
            hospital.incorporarPaciente(this); // Se incorpora el paciente al hospital asignado, asegurando la bidireccionalidad.
        }
    }
    
    // Agregar cita al paaciente. 
    public void addCita( Cita cita ) { 
        
        Validaciones.noNulo(cita, "La cita a asignar no puede ser nula.");
        
        citas.add(cita); 
    }
    
    public List<Cita> getCitas() { 
        return Collections.unmodifiableList(citas);
    }
    
}
