/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class CompetidorElite extends Competidor {

    private int medallas;

    public CompetidorElite(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, int medallas) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.medallas = medallas;
    }

    @Override
    public String toString() {
        return super.toString() + ", Medallas: " + medallas;
    }
}