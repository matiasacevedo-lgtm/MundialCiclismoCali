/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class Competencia {

    private String nombreEvento;
    private Equipo[] equipos;
    private int contador;

    public Competencia(String nombreEvento) {
        this.nombreEvento = nombreEvento;
        equipos = new Equipo[30];
        contador = 0;
    }

    public void agregarEquipo(Equipo e) {
        if (contador < equipos.length) {
            equipos[contador] = e;
            contador++;
        }
    }

    public String generarReporte() {
        String reporte = "Evento: " + nombreEvento + "\n";

        for (int i = 0; i < contador; i++) {
            reporte += equipos[i].obtenerDatosEquipo() + "\n";
        }

        return reporte;
    }
}