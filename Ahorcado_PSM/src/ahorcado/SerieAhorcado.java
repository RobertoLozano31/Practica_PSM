package ahorcado;

public class SerieAhorcado
{
    private int proponedorActual;
    private int partidasJugadas;

    public SerieAhorcado()
    {
        this.proponedorActual = 1;
        this.partidasJugadas = 0;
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
        partidasJugadas++;
    }

    public int getPartidasJugadas()
    {
        return partidasJugadas;
    }
}