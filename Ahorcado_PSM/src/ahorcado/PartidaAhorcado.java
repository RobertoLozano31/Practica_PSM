package ahorcado;

public class PartidaAhorcado
{
    private String palabraSecreta;
    private char[] progreso;

    public PartidaAhorcado(String palabraSecreta)
    {
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];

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

        return acierto;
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
}