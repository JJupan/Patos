package service;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;

import static org.junit.Assert.*;

public class MuteSoundTest {
    private SoundBehavior sb;
    private ByteArrayOutputStream out;

    @Before
    public void Before() throws Exception {
        sb = new MuteSound();
        out = new ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
    }

    @Test
    public void testToString() {
        String esperado = "MuteSound{}";
        String obtenido = sb.toString();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestMakeSound() {
        sb.MakeSound();
        String obtenido = out.toString().toLowerCase().trim();
        String esperado = "<<mute>>";
        assertEquals( esperado, obtenido);
    }
}