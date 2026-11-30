/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.entidades;

/**
 *
 * @author Mateo
 */
class Validaciones {
    // Constructor privado
    private Validaciones() {
    }

    // Validar texto obligatorio
    static String textoObligatorio(String valor, String mensajeError) {

        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }

        return valor.trim();
    }

    // Validar que un objeto no sea nulo
    static void noNulo(Object valor, String mensajeError) {
        
        if (valor == null) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    // Comprobar que todos los caracteres sean dígitos
    static boolean sonDigitos(String texto) {

        if (texto == null || texto.isEmpty()) {
            return false;
        }

        for (int i = 0; i < texto.length(); i++) {

            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }

        return true;
    }
}
