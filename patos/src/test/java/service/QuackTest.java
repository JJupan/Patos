package service;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;

import static org.junit.Assert.*;

public class QuackTest {
    private SoundBehavior sb;
    private ByteArrayOutputStream out;

    @Before
    public void Before() throws Exception {
        sb = new Quack();
        out = new ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
    }

    @Test
    public void testToString() {
        String esperado = "Quack{}";
        String obtenido = sb.toString();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestMakeSound() {
        sb.MakeSound();
        String obtenido = out.toString().toLowerCase().trim();
        String esperado = "quack";
        assertEquals( esperado, obtenido);
    }
}