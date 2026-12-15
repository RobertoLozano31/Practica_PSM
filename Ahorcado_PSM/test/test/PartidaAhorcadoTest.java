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
}
