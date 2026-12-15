package ahorcado;

public class Main
{
    public static void main(String[] args)
    {
        Diccionario diccionario = new Diccionario();
        String palabra = diccionario.obtenerPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");
        System.out.println("Palabra secreta (" + partida.getLongitudPalabra() + " letras): "
                			+ partida.obtenerPalabraOculta());
    }
}
