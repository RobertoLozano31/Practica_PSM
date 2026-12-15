package ahorcado;

import java.util.Random;

public class Diccionario
{
    private static final String[] PALABRAS = 
	{
        "PROGRAMACION", "ALGORITMO", "COMPILADOR", "VARIABLE", "HERENCIA",
        "POLIMORFISMO", "INTERFAZ", "EXCEPCION", "ARQUITECTURA", "REPOSITORIO",
        "ITERACION", "METRICA", "SOFTWARE", "DEPURACION", "ESTRUCTURA"
    };

    private final Random random;

    public Diccionario()
    {
        this.random = new Random();
    }

    public String obtenerPalabraAleatoria()
    {
        int indice = random.nextInt(PALABRAS.length);
        return PALABRAS[indice];
    }
}
