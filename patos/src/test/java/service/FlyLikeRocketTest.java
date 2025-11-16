package service;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;

import static org.junit.Assert.*;

public class FlyLikeRocketTest {
    private FlyBehavior fb;
    private ByteArrayOutputStream out;

    @Before
    public void Before() throws Exception {
        fb = new FlyLikeRocket();
        out = new ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
    }

    @Test
    public void testToString() {
        String esperado = "FlyLikeRocket{}";
        String obtenido = fb.toString();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestMakeSound() {
        fb.fly();
        String obtenido = out.toString().toLowerCase().trim();
        String esperado = "me disparo como un cohete";
        assertEquals( esperado, obtenido);
    }
}