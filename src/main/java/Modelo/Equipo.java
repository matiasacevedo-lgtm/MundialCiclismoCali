/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class Equipo {

    private String nombre;
    private String pais;
    private Competidor[] competidores;
    private int contador;

    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        competidores = new Competidor[10];
        contador = 0;
    }

    public void agregarCompetidor(Competidor c) {
        if (contador < competidores.length) {
            competidores[contador] = c;
            contador++;
        }
    }

    public String obtenerDatosEquipo() {
        String datos = "Equipo: " + nombre + " (" + pais + ")\n";
        for (int i = 0; i < contador; i++) {
            datos += competidores[i] + "\n";
        }
        return datos;
    }
}