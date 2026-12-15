package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ahorcado.PartidaAhorcado;

class PartidaAhorcadoTest
{
    private PartidaAhorcado partida;

    @BeforeEach
    void setUp()
    {
        partida = new PartidaAhorcado("JAVA");
    }

    @Test
    void testInicializacionConGuiones()
    {
        assertEquals(4, partida.getLongitudPalabra());
        assertEquals("_ _ _ _", partida.obtenerPalabraOculta());
    }

    @Test
    void testProbarLetraAcertadaVariasPosiciones()
    {
        boolean acierto = partida.probarLetra('A');

        assertTrue(acierto);
        assertEquals("_ A _ A", partida.obtenerPalabraOculta());
    }

    @Test
    void testProbarLetraMinuscula()
    {
        boolean acierto = partida.probarLetra('j');

        assertTrue(acierto);
        assertEquals("J _ _ _", partida.obtenerPalabraOculta());
    }

    @Test
    void testProbarLetraFallida()
    {
        boolean acierto = partida.probarLetra('Z');

        assertFalse(acierto);
        assertEquals("_ _ _ _", partida.obtenerPalabraOculta());
    }
}
