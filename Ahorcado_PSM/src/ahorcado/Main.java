package ahorcado;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Diccionario diccionario = new Diccionario();
        String palabra = diccionario.obtenerPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");
        System.out.println("Palabra secreta (" + partida.getLongitudPalabra() + " letras): "
                + partida.obtenerPalabraOculta());

        boolean salir = false;
        while (!salir)
        {
            System.out.print("\nIntroduce una letra (o 0 para salir): ");
            String entrada = scanner.nextLine();

            if (entrada.equals("0"))
            {
                salir = true;
            }
            
            else if (entrada.length() > 0)
            {
                char letra = entrada.charAt(0);
                boolean acierto = partida.probarLetra(letra);

                if (acierto)
                {
                    System.out.println("¡Acierto! La letra '" + Character.toUpperCase(letra) + "' está en la palabra.");
                }
                
                else
                {
                    System.out.println("Fallo. La letra '" + Character.toUpperCase(letra) + "' no está.");
                }

                System.out.println("Progreso: " + partida.obtenerPalabraOculta());
            }
        }

        scanner.close();
        System.out.println("Ejecución finalizada.");
    }
}