package service;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class RedheadDuckTest {

    private Duck d2;
    private ByteArrayOutputStream out;

    @Before
    public void setUp() throws Exception {
        d2 = new RedheadDuck();
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Test
    public void testDisplay() {
        d2.display();
        String salida = out.toString().toLowerCase().trim();
        assertTrue(salida.contains("hola soy un pato de cabeza roja quack"));
    }

    @Test
    public void testNadar() {
        d2.Nadar();
        String salida = out.toString().toLowerCase().trim();
        assertTrue(salida.contains("puedo nadar incluso flotar"));
    }

    @Test
    public void TestFly() {
        d2.PerformFly();
        String obtenido = out.toString().toLowerCase().trim();
        String esperado = "puedo volar :v y soy de los rojos";
        assertEquals( esperado, obtenido);
    }

    @Test
    public void testToString() {
        String esperado = "RedheadDuck{}";
        String obtenido = d2.toString();
        assertEquals(esperado, obtenido);
    }
}
