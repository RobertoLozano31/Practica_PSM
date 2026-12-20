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
        assertEquals(0, partida.getIntentosFallidos());
        assertEquals(6, partida.getIntentosRestantes());
        assertFalse(partida.estaTerminada());
    }

    @Test
    void testProbarLetraAcertadaVariasPosiciones()
    {
        boolean acierto = partida.probarLetra('A');

        assertTrue(acierto);
        assertEquals("_ A _ A", partida.obtenerPalabraOculta());
        assertEquals(0, partida.getIntentosFallidos());
    }

    @Test
    void testProbarLetraMinuscula()
    {
        boolean acierto = partida.probarLetra('j');

        assertTrue(acierto);
        assertEquals("J _ _ _", partida.obtenerPalabraOculta());
    }

    @Test
    void testProbarLetraFallidaIncrementaErrores()
    {
        boolean acierto = partida.probarLetra('Z');

        assertFalse(acierto);
        assertEquals("_ _ _ _", partida.obtenerPalabraOculta());
        assertEquals(1, partida.getIntentosFallidos());
        assertEquals(5, partida.getIntentosRestantes());
    }

    @Test
    void testMaximoSeisIntentosFallidosYDerrota()
    {
        char[] letrasErroneas = { 'B', 'C', 'D', 'E', 'F', 'G', 'H' };

        for (int i = 0; i < letrasErroneas.length; i++)
        {
            partida.probarLetra(letrasErroneas[i]);
        }

        assertEquals(6, partida.getIntentosFallidos());
        assertEquals(0, partida.getIntentosRestantes());
        assertTrue(partida.estaPerdida());
        assertFalse(partida.estaGanada());
        assertTrue(partida.estaTerminada());
    }

    @Test
    void testVictoriaAlAdivinarTodasLasLetras()
    {
        partida.probarLetra('J');
        partida.probarLetra('A');
        assertFalse(partida.estaGanada());

        partida.probarLetra('V');
        assertTrue(partida.estaGanada());
        assertFalse(partida.estaPerdida());
        assertTrue(partida.estaTerminada());
    }
    
    @Test
    void testLetraFallidaRepetidaNoConsumeIntento()
    {
        assertFalse(partida.probarLetra('Z'));
        assertEquals(1, partida.getIntentosFallidos());

        assertFalse(partida.probarLetra('Z'));
        assertFalse(partida.probarLetra('z'));
        assertEquals(1, partida.getIntentosFallidos());
        assertEquals(5, partida.getIntentosRestantes());
        assertTrue(partida.yaFueProbada('Z'));
        assertEquals("Z", partida.getLetrasProbadas());
    }

    @Test
    void testLetraAcertadaRepetidaNoAlteraProgresoNiIntentos()
    {
        assertTrue(partida.probarLetra('A'));
        assertEquals("_ A _ A", partida.obtenerPalabraOculta());
        assertEquals(0, partida.getIntentosFallidos());

        assertTrue(partida.probarLetra('a'));
        assertEquals("_ A _ A", partida.obtenerPalabraOculta());
        assertEquals(0, partida.getIntentosFallidos());
        assertTrue(partida.yaFueProbada('A'));
        assertEquals("A", partida.getLetrasProbadas());
    }
}