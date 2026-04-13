/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import Controlador.ControladorCompetencia;
import Modelo.*;

/**
 *
 * @author HP
 */

public class VistaCompetencia {

    public void iniciar() {

        ControladorCompetencia ctrl = new ControladorCompetencia("Mundial Ciclismo");

        Equipo eq1 = new Equipo("Equipo A", "Colombia");

        Competidor c1 = new CompetidorElite("Juan", 25, "Colombia", 1, 1.75, 70, 5);
        Competidor c2 = new CompetidorAmateur("Pedro", 22, "Colombia", 10, 1.70, 65, "Club X");

        eq1.agregarCompetidor(c1);
        eq1.agregarCompetidor(c2);

        ctrl.agregarEquipo(eq1);

        System.out.println(ctrl.generarReporte());
    }
}