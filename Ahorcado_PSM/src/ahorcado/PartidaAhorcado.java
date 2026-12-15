package ahorcado;

public class PartidaAhorcado
{
    public static final int MAX_INTENTOS = 6;

    private String palabraSecreta;
    private char[] progreso;
    private int intentosFallidos;

    public PartidaAhorcado(String palabraSecreta)
    {
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        this.intentosFallidos = 0;

        for (int i = 0; i < this.progreso.length; i++)
        {
            this.progreso[i] = '_';
        }
    }

    public boolean probarLetra(char letra)
    {
        char letraMayuscula = Character.toUpperCase(letra);
        boolean acierto = false;

        for (int i = 0; i < palabraSecreta.length(); i++)
        {
            if (palabraSecreta.charAt(i) == letraMayuscula)
            {
                progreso[i] = letraMayuscula;
                acierto = true;
            }
        }

        if (!acierto && intentosFallidos < MAX_INTENTOS)
        {
            intentosFallidos++;
        }

        return acierto;
    }

    public boolean estaGanada()
    {
        for (int i = 0; i < progreso.length; i++)
        {
            if (progreso[i] == '_')
            {
                return false;
            }
        }
        return true;
    }

    public boolean estaPerdida()
    {
        return intentosFallidos >= MAX_INTENTOS && !estaGanada();
    }

    public boolean estaTerminada()
    {
        return estaGanada() || estaPerdida();
    }

    public String obtenerPalabraOculta()
    {
        String resultado = "";

        for (int i = 0; i < progreso.length; i++)
        {
            resultado = resultado + progreso[i];
            if (i < progreso.length - 1)
            {
                resultado = resultado + " ";
            }
        }

        return resultado;
    }

    public int getLongitudPalabra()
    {
        return palabraSecreta.length();
    }

    public String getPalabraSecreta()
    {
        return palabraSecreta;
    }

    public int getIntentosFallidos()
    {
        return intentosFallidos;
    }

    public int getIntentosRestantes()
    {
        return MAX_INTENTOS - intentosFallidos;
    }
}