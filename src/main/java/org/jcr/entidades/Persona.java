/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

import java.time.LocalDate;
import org.jcr.enums.TipoSangre;

/**
 *
 * @author Mateo
 */
public abstract class Persona {
    protected String nombre; 
    protected String apellido; 
    protected String dni; 
    protected LocalDate fechaNacimiento; 
    protected TipoSangre tipoSangre; 

    public Persona(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre) {
        this.nombre = Validaciones.textoObligatorio(nombre, "El nombre no puede estar vacio.");
        this.apellido = Validaciones.textoObligatorio(apellido, "El apellido no puede estar vacio");
        this.dni = validarDni(dni);
        
        Validaciones.noNulo(fechaNacimiento, "La fecha de nacimiento de la persona no puede ser nula.");
        this.fechaNacimiento = fechaNacimiento; 
        
        Validaciones.noNulo(tipoSangre, "El tipo de sangre de la persona no puede ser nulo.");
        this.tipoSangre = tipoSangre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public TipoSangre getTipoSangre() {
        return tipoSangre;
    }
    
    public String getNombreCompleto() {
        return nombre + " " + apellido ;
    }
    
    
    private String validarDni(String dni) {

        if (dni == null || (dni.length() != 7 && dni.length() != 8) || !Validaciones.sonDigitos(dni)) {
            
            throw new IllegalArgumentException("DNI Invalido");
        }
        
        return dni;
    }

    
    
    public int getEdad() {

        LocalDate fechaActual = LocalDate.now();

        int edad = fechaActual.getYear() - fechaNacimiento.getYear();

        // Evaluamos de que el mes actual sea menor al de la fecha de nacimiento, o bien que el dia del mismo mes sea menor al dia
        // de la fecha de nacimiento, corroborando de que aun no se ha cumplido el anio... 
        if (fechaActual.getMonthValue() < fechaNacimiento.getMonthValue()
                || (fechaActual.getMonthValue() == fechaNacimiento.getMonthValue()
                && fechaActual.getDayOfMonth() < fechaNacimiento.getDayOfMonth())) {

            edad--;
        }

        return edad;
    }

}


