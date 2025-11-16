package service;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;

import static org.junit.Assert.*;

public class RubberDuckTest {
    private Duck d1;
    private ByteArrayOutputStream coo;

    @Before
    public void Before() throws Exception {
        d1 = new RubberDuck();
        coo = new ByteArrayOutputStream();
        System.setOut( new java.io.PrintStream(coo));
    }

    @Test
    public void testDisplay() {
        d1.display();
        assertTrue(coo.toString().toLowerCase().contains("squeak"));
    }
    @Test
    public void testSwim() {
        d1.Nadar();
        assertTrue(coo.toString().toLowerCase().contains("puedo nadar incluso flotar"));
    }
    @Test
    public void testFly() {
        d1.PerformFly();
        assertTrue(coo.toString().toLowerCase().contains("no puede volar"));

    }
    @Test
    public void testsqueak() {
        d1.PerformSound();
        assertTrue(coo.toString().contains("Squeak"));
    }

    @Test
    public void testToString() {
        String esperado = "rubberduck()";
        String obtenido = d1.toString().toLowerCase();
        assertEquals(esperado, obtenido);
    }
}