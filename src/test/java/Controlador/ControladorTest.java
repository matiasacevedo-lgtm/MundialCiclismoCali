/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Controlador;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Modelo.*;

/**
 *
 * @author HP
 */
public class ControladorTest {

    @Test
    public void testCompetencia() {
        ControladorCompetencia ctrl = new ControladorCompetencia("Test");
        Equipo eq = new Equipo("A", "Col");
        ctrl.agregarEquipo(eq);

        assertNotNull(ctrl.generarReporte());
    }
}
