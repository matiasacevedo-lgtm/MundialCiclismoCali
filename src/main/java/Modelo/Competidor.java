/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class Competidor {

    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;
    private double peso;
    private int puntos;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
        this.puntos = 0;
    }

    // getters y setters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPais() { return pais; }

    public void actualizarRanking(int puntosObtenidos) {
        this.puntos += puntosObtenidos;
        this.rankingMundial -= puntosObtenidos / 10;
    }

    // Sobrecarga 1
    public void actualizarRanking(int puntosObtenidos, int bonus) {
        if (puntosObtenidos > 0) {
            if (bonus > 0) {
                this.puntos += (puntosObtenidos + bonus);
            } else {
                this.puntos += puntosObtenidos;
            }
        }
    }

    public String obtenerDatos() {
        return "Nombre: " + nombre + ", Pais: " + pais + ", Ranking: " + rankingMundial;
    }

    @Override
    public String toString() {
        return obtenerDatos();
    }
}
