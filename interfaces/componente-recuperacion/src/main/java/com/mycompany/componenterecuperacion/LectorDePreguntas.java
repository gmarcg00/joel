/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.componenterecuperacion;

import java.io.Serializable;

/**
 *
 * @author pc
 */
public class LectorDePreguntas implements Serializable{
    
    private String nombreFichero;

    public LectorDePreguntas() {
        
    }

    public String getNombreFichero() {
        return nombreFichero;
    }

    public void setNombreFichero(String nombreFichero) {
        this.nombreFichero = nombreFichero;
    }
    
    public String[] dameUltimaPreguntaSeleccionada() {
       return null; 
    }
    
    public String[] dameUnaPregunta() {
       return null; 
    }
    
}
