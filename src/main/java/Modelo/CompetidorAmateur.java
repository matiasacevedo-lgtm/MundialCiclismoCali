/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class CompetidorAmateur extends Competidor {

    private String club;

    public CompetidorAmateur(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, String club) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.club = club;
    }

    @Override
    public String toString() {
        return super.toString() + ", Club: " + club;
    }
}