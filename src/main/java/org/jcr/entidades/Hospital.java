/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 *
 * @author Mateo
 */
public class Hospital {
    private String nombre; 
    private String direccion; 
    private String telefono; 
    private List<Departamento> departamentos; 
    private List<Paciente> pacientes;

    public Hospital(String nombre, String direccion, String telefono) {
        
        this.nombre = Validaciones.textoObligatorio(nombre, "El nombre del Hospital no puede estar vacio.");
        this.direccion = Validaciones.textoObligatorio(direccion, "La direccion del Hospital no puede estar vacia.");
        this.telefono = Validaciones.textoObligatorio(telefono, "El telefon del Hospital no puede estar vacio.");
        this.departamentos = new ArrayList<>();
        this.pacientes = new ArrayList<>();
    }
    
    // Agregaciones bidireccionales | Departamentos y Pacientes 
    
    public void agregarDepartamento( Departamento departamento ) { 
        Validaciones.noNulo(departamento, "El departamento no puede ser nulo.");

        departamento.setHospital(this);
    }
    
    public void agregarPaciente ( Paciente paciente ) { 
        Validaciones.noNulo(paciente, "El paciente no puede ser nulo.");
        
        paciente.setHospital(this);
        
    }
    
    
    
    // Getters 

    public List<Departamento> getDepartamentos() {
        return Collections.unmodifiableList(departamentos);
    }

    public List<Paciente> getPacientes() {
        return Collections.unmodifiableList(pacientes);
    }
    
    // Métodos internos para la relación Hospital - Departamento
    void quitarDepartamento(Departamento departamento) {
        departamentos.remove(departamento);
    }

    void incorporarDepartamento(Departamento departamento) {
        if (!departamentos.contains(departamento)) {
            departamentos.add(departamento);
        }
    }
    
    // Métodos internos para la relación Hospital - Paciente
    void quitarPaciente(Paciente paciente) {
        pacientes.remove(paciente);
    }

    void incorporarPaciente(Paciente paciente) {
        if (!pacientes.contains(paciente)) {
            pacientes.add(paciente);
        }
    }
    
    
    // Lista interna de departamentos y pacientes - uso interno entre clases del mismo paquete (entidades)
    
    List<Departamento> getInternalDepartamentos() { 
        return departamentos;
    }
    
    
    List<Paciente> getInternalPacientes() { 
        return pacientes;
    }
    
    

    
    
    
    
}
