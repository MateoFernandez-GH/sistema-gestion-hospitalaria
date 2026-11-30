/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package org.jcr.excepciones;

/**
 *
 * @author Mateo
 */
public class CitaException extends Exception {

    /**
     * Creates a new instance of <code>CitaException</code> without detail message.
     */
    public CitaException() {
    }

    /**
     * Constructs an instance of <code>CitaException</code> with the specified detail message.
     *
     * @param msg the detail message.
     */
    public CitaException(String msg) {
        super(msg);
    }
    
    
    public CitaException(String msg, Throwable causa) {
        super(msg, causa);
    }
    // Al utilizar Throwable como parámetro, nuestro constructor admite cualquier objeto que
    // pueda actuar como causa de una excepción, no solamente otra Exception... ( Exception / Error  )
    
}
