/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Mateo
 */
public class Sala {
    private String numero; 
    private String tipo; 
    private Departamento departamento; 
    private List<Cita> citas; 

    Sala(String numero, String tipo, Departamento departamento) {
                
        this.numero = Validaciones.textoObligatorio(numero, "Numero de sala invalido.");
        this.tipo = Validaciones.textoObligatorio(tipo, "Tipo de sala invalido.");
        Validaciones.noNulo( departamento, "El departamento no puede ser nulo." );
        this.departamento = departamento;
        this.citas = new ArrayList<>();
    }

        
    // Getters 
    
    public String getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public Departamento getDepartamento() {
        return departamento;
    }
    
    public List<Cita> getCitas() { 
        return Collections.unmodifiableList(citas); 
    }
    
    // Agregar cita 
    
    public void addCita(Cita cita) {

        Validaciones.noNulo(cita, "La cita no puede ser nula.");

        this.citas.add(cita);
    }
    
    
    
    
}
