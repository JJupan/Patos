package service;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class MallarDuckTest {

    private Duck d1;
    private ByteArrayOutputStream out;

    @Before
    public void Before() throws Exception {
        d1 = new MallarDuck();
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Test
    public void testDisplay() {
        d1.display();
        String salida = out.toString().trim();
        assertTrue(salida.contains("hola, soy un pato mallard quack"));
    }

    @Test
    public void testVolar() {
        d1.PerformFly();
        String salida = out.toString().trim();
        assertTrue(salida.contains("hola, estoy volando como un mallard"));
    }

    @Test
    public void testNadar() {
        d1.Nadar();
        String salida = out.toString().trim();
        assertTrue(out.toString().toLowerCase().contains("puedo nadar incluso flotar"));
    }

    @Test
    public void testToString() {
        String esperado = "MallarDuck{}";
        assertEquals(esperado, d1.toString());
    }

    @Test
    public void testQuack() {
        d1.PerformSound();
        assertTrue(out.toString().toLowerCase().contains("quack"));

    }

    @Test
    public void testPerformFly() {
        d1.PerformFly();
        assertTrue(out.toString().toLowerCase().contains("hola, estoy volando como un mallard"));
    }

    @Test
    public void testPerformSound() {
        d1.PerformSound();
        assertTrue(out.toString().toLowerCase().contains("quack"));
    }
}
