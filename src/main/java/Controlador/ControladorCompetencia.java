/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.*;

public class ControladorCompetencia {
/**
 *
 * @author HP
 */


    private Competencia competencia;

    public ControladorCompetencia(String nombre) {
        competencia = new Competencia(nombre);
    }

    public void agregarEquipo(Equipo e) {
        competencia.agregarEquipo(e);
    }

    public String generarReporte() {
        return competencia.generarReporte();
    }
}
