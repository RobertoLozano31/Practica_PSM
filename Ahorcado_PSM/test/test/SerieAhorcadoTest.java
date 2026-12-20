package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ahorcado.SerieAhorcado;

class SerieAhorcadoTest
{
    private SerieAhorcado serie;

    @BeforeEach
    void setUp()
    {
        serie = new SerieAhorcado();
    }

    @Test
    void testEstadoInicialSerie()
    {
        assertEquals(1, serie.getProponedorActual());
        assertEquals(2, serie.getAdivinadorActual());
        assertEquals(0, serie.getPartidasJugadas());
        assertEquals(0, serie.getVictoriasJugador1());
        assertEquals(0, serie.getVictoriasJugador2());
        assertFalse(serie.estaTerminada());
        assertEquals(0, serie.getGanadorSerie());
        assertEquals("Jugador 1: 0 - Jugador 2: 0", serie.obtenerMarcador());
    }

    @Test
    void testAlternanciaRolesYSumaPuntos()
    {
        // Ronda 1: propone J1, adivina J2 -> gana adivinador (J2)
        serie.registrarResultado(true);
        assertEquals(0, serie.getVictoriasJugador1());
        assertEquals(1, serie.getVictoriasJugador2());
        assertEquals(1, serie.getPartidasJugadas());
        assertEquals(2, serie.getProponedorActual());
        assertEquals(1, serie.getAdivinadorActual());
        assertFalse(serie.estaTerminada());

        // Ronda 2: propone J2, adivina J1 -> gana proponedor (J2)
        serie.registrarResultado(false);
        assertEquals(0, serie.getVictoriasJugador1());
        assertEquals(2, serie.getVictoriasJugador2());
        assertEquals(2, serie.getPartidasJugadas());
        assertEquals(1, serie.getProponedorActual());
        assertEquals(2, serie.getAdivinadorActual());
        assertFalse(serie.estaTerminada());
    }

    @Test
    void testVictoriaTresACeroNoAceptaMasResultados()
    {
        serie.registrarResultado(true);  // J2 = 1
        serie.registrarResultado(false); // J2 = 2
        serie.registrarResultado(true);  // J2 = 3 (fin)

        assertTrue(serie.estaTerminada());
        assertEquals(2, serie.getGanadorSerie());
        assertEquals(3, serie.getPartidasJugadas());
        assertEquals(0, serie.getVictoriasJugador1());
        assertEquals(3, serie.getVictoriasJugador2());

        // Una llamada extra no debe alterar el marcador ni las partidas
        serie.registrarResultado(true);
        assertEquals(3, serie.getPartidasJugadas());
        assertEquals(0, serie.getVictoriasJugador1());
        assertEquals(3, serie.getVictoriasJugador2());
        assertEquals(2, serie.getGanadorSerie());
    }

    @Test
    void testVictoriaTresADosEnCincoPartidas()
    {
        serie.registrarResultado(false); // R1 (prop J1): J1 = 1
        serie.registrarResultado(false); // R2 (prop J2): J2 = 1
        serie.registrarResultado(true);  // R3 (prop J1): J2 = 2
        serie.registrarResultado(true);  // R4 (prop J2): J1 = 2
        serie.registrarResultado(false); // R5 (prop J1): J1 = 3

        assertTrue(serie.estaTerminada());
        assertEquals(1, serie.getGanadorSerie());
        assertEquals(5, serie.getPartidasJugadas());
        assertEquals(3, serie.getVictoriasJugador1());
        assertEquals(2, serie.getVictoriasJugador2());
        assertEquals("Jugador 1: 3 - Jugador 2: 2", serie.obtenerMarcador());
    }
}
