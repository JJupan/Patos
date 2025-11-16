package service;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class ModelDuckTest {

    private Duck d7;
    private ByteArrayOutputStream out;

    @Before
    public void Before() throws Exception {
        d7 = new ModelDuck();
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Test
    public void testDisplay() {
        d7.display();
        String salida = out.toString().trim();
        assertTrue(salida.contains("<<mute>>"));
    }

    @Test
    public void testVolar() {
        d7.PerformFly();
        String salida = out.toString().trim();
        assertTrue(salida.contains("me disparo como un cohete"));
    }


    @Test
    public void testToString() {
        String esperado = "ModelDuck{}";
        assertEquals(esperado, d7.toString());
    }


    @Test
    public void testPerformFly() {
        d7.PerformFly();
        assertTrue(out.toString().toLowerCase().contains("me disparo como un cohete"));
    }

    @Test
    public void testPerformSound() {
        d7.PerformSound();
        assertTrue(out.toString().toLowerCase().contains("<<mute>>"));
    }
}
