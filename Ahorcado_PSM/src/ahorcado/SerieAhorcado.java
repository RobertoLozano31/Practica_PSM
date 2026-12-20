package ahorcado;

public class SerieAhorcado
{
    public static final int MAX_PARTIDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private int proponedorActual;
    private int partidasJugadas;
    private int victoriasJugador1;
    private int victoriasJugador2;

    public SerieAhorcado()
    {
        this.proponedorActual = 1;
        this.partidasJugadas = 0;
        this.victoriasJugador1 = 0;
        this.victoriasJugador2 = 0;
    }

    public int getProponedorActual()
    {
        return proponedorActual;
    }

    public int getAdivinadorActual()
    {
        if (proponedorActual == 1)
        {
            return 2;
        }
        return 1;
    }

    public void alternarRoles()
    {
        if (proponedorActual == 1)
        {
            proponedorActual = 2;
        }
        else
        {
            proponedorActual = 1;
        }
    }

    public void registrarResultado(boolean ganoAdivinador)
    {
        if (estaTerminada())
        {
            return;
        }

        int ganadorRonda;
        if (ganoAdivinador)
        {
            ganadorRonda = getAdivinadorActual();
        }
        else
        {
            ganadorRonda = getProponedorActual();
        }

        if (ganadorRonda == 1)
        {
            victoriasJugador1++;
        }
        else
        {
            victoriasJugador2++;
        }

        partidasJugadas++;

        if (!estaTerminada())
        {
            alternarRoles();
        }
    }

    public boolean estaTerminada()
    {
        return victoriasJugador1 >= VICTORIAS_PARA_GANAR
                || victoriasJugador2 >= VICTORIAS_PARA_GANAR
                || partidasJugadas >= MAX_PARTIDAS;
    }

    public int getGanadorSerie()
    {
        if (victoriasJugador1 >= VICTORIAS_PARA_GANAR)
        {
            return 1;
        }
        if (victoriasJugador2 >= VICTORIAS_PARA_GANAR)
        {
            return 2;
        }
        return 0;
    }

    public String obtenerMarcador()
    {
        return "Jugador 1: " + victoriasJugador1 + " - Jugador 2: " + victoriasJugador2;
    }

    public int getPartidasJugadas()
    {
        return partidasJugadas;
    }

    public int getVictoriasJugador1()
    {
        return victoriasJugador1;
    }

    public int getVictoriasJugador2()
    {
        return victoriasJugador2;
    }
}