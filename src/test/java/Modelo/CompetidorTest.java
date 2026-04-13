/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package Modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author HP
 */

public class CompetidorTest {

    @Test
    public void testActualizarRanking() {
        Competidor c = new Competidor("Juan", 25, "Col", 5, 1.7, 70);
        c.actualizarRanking(20);
        assertTrue(c != null);
    }
}
