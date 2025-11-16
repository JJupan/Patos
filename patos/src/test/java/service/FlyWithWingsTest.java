package service;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;

import static org.junit.Assert.*;

public class FlyWithWingsTest {
    private FlyBehavior fb;
    private ByteArrayOutputStream out;

    @Before
    public void Before() throws Exception {
        fb = new FlyWithWings();
        out = new ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
    }

    @Test
    public void TestToString() {
        String esperado = "FlyWithWings{}";
        String obtenido = fb.toString();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestFly() {
        fb.fly();
        String obtenido = out.toString().trim();
        String esperado = "puede volar :v";
        assertEquals(esperado, obtenido);
    }
}
