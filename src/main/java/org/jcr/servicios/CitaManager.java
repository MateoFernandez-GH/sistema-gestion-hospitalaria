/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jcr.servicios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.jcr.entidades.Cita;
import org.jcr.entidades.Medico;
import org.jcr.entidades.Paciente;
import org.jcr.entidades.Sala;
import org.jcr.excepciones.CitaException;

/**
 *
 * @author Mateo
 */
public class CitaManager implements CitaService {

    private static int HORAS_ENTRE_CITAS = 2 ;
    private List<Cita> citas ; 

    public CitaManager() {
        this.citas = new ArrayList<>();
    }

    
    
    // Metodos sobrescritos por parte de la implementacion de CitaService
    
    
    @Override
    public Cita programarCita(Paciente paciente, Medico medico, Sala sala, LocalDateTime fechaHora, double costo) throws CitaException {
     
        // 1er paso, validamos los parametros que recibe 
        if (paciente == null || medico == null || sala == null ) {
            throw new CitaException("El paciente, medico y sala son obligatorios.");
        }

        if ( fechaHora == null || fechaHora.isBefore(LocalDateTime.now())) {
            throw new CitaException("La fecha de la cita no puede ser nula o anterior a la fecha acutal.");
        }
        
        if (!(costo>0)) {
            throw new CitaException("El costo de la cita debe ser mayor que cero.");
        }
        
        // 2do paso, comprobamos que las especialidades entre medidcos y departamentos de las salas sean compatibles
        if ( medico.getEspecialidad() != sala.getDepartamento().getEspecialidad() ) {
            throw new CitaException("La especialidad del medico no coincide con la del departamento de la sala.");
        }
        
        
        // 3er paso, comprobamos que no haya superposicion de citas tanto sea por medico como por sala
        if (tieneConflicto(fechaHora, medico.getCitas())) {
        throw new CitaException( "El médico ya tiene otra cita dentro del intervalo de dos horas.");
        }

        if (tieneConflicto(fechaHora, sala.getCitas())) {
            throw new CitaException( "La sala ya tiene otra cita dentro del intervalo de dos horas." );
        }
        
        // Si todas estas validaciones fueron superadas... 
        
        Cita cita = new Cita( paciente, medico, sala, fechaHora, costo );
        citas.add(cita);
        
              
        paciente.addCita(cita);
        medico.addCita(cita);
        sala.addCita(cita);
        
        return cita; 

    }

    @Override
    public List<Cita> getCitasPorPaciente(Paciente paciente) {
        
        List<Cita> resultado = new ArrayList<>();
        
        for (Cita cita : citas) {
            if (cita.getPaciente() == paciente ){
                resultado.add(cita);
            }
        }
        return resultado;
    }     
   

    @Override
    public List<Cita> getCitasPorMedico(Medico medico) {
        
        List<Cita> resultado = new ArrayList<>();

        for (Cita cita : citas) {
            if (cita.getMedico() == medico ){
                resultado.add(cita);
            }
        }
        return resultado;

    }

    @Override
    public List<Cita> getCitasPorSala(Sala sala) {
        
        List<Cita> resultado = new ArrayList<>();

        for (Cita cita : citas) {
            if (cita.getSala() == sala ){
                resultado.add(cita);
            }
        }
        return resultado;
    }
 
    
    
    // Metodo auxiliar p/ programarCita 
    
    private boolean tieneConflicto(
            
        LocalDateTime fechaHora,
        List<Cita> citasExistentes) {

        for (Cita cita : citasExistentes) {

            LocalDateTime limiteInferior =
                    cita.getFechaHora().minusHours(HORAS_ENTRE_CITAS);

            LocalDateTime limiteSuperior =
                    cita.getFechaHora().plusHours(HORAS_ENTRE_CITAS);

            if (fechaHora.isAfter(limiteInferior)
                    && fechaHora.isBefore(limiteSuperior)) {

                return true;
            }
        }

        return false;
    }
    
    
  
    
    
    
    
    
    
    
    
    
}
