/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

/**
 *
 * @author Mateo
 */
public class Matricula {
    private String numero; 

    public Matricula(String numero) {
        this.numero = validarMatricula(numero);
    }

    public String getNumero() {
        return numero;
    }

    // Método de validación
    private String validarMatricula(String numero) {

        numero = Validaciones.textoObligatorio( numero, "El número de matrícula no puede estar vacío.");

        if (!numero.startsWith("MP-")) {
            throw new IllegalArgumentException("La matrícula debe comenzar con MP-.");
        }

        String digitos = numero.substring(3); // Extrae unicamente los elementos desde el indice 3 en adelante, para verificar el tipo

        if ((digitos.length() < 4 || digitos.length() > 6) || !Validaciones.sonDigitos(digitos)) {

            throw new IllegalArgumentException("La matrícula debe contener entre 4 y 6 dígitos.");
        }

        return numero;
    
    }
    
    
    
    
}
