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
        VistaConsola vista = new VistaConsola();

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");
        vista.mostrarAhorcado(partida.getIntentosFallidos());
        System.out.println("Palabra secreta (" + partida.getLongitudPalabra() + " letras): "
                + partida.obtenerPalabraOculta());

        boolean salir = false;
        while (!salir && !partida.estaTerminada())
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
                char letraMayuscula = Character.toUpperCase(letra);

                if (partida.yaFueProbada(letra))
                {
                    System.out.println("Ya habías introducido la letra '" + letraMayuscula
                            + "'. No consume intento.");
                }
                else
                {
                    boolean acierto = partida.probarLetra(letra);

                    if (acierto)
                    {
                        System.out.println("¡Acierto! La letra '" + letraMayuscula + "' está en la palabra.");
                    }
                    else
                    {
                        System.out.println("Fallo. La letra '" + letraMayuscula + "' no está.");
                    }
                }

                vista.mostrarAhorcado(partida.getIntentosFallidos());
                System.out.println("Errores: " + partida.getIntentosFallidos() + "/" + PartidaAhorcado.MAX_INTENTOS
                        + " (Intentos restantes: " + partida.getIntentosRestantes() + ")");
                System.out.println("Letras probadas: " + partida.getLetrasProbadas());
                System.out.println("Progreso: " + partida.obtenerPalabraOculta());
            }
        }

        System.out.println("\n=================================");
        if (partida.estaGanada())
        {
            System.out.println("¡VICTORIA! Has adivinado la palabra: " + partida.getPalabraSecreta());
        }
        else if (partida.estaPerdida())
        {
            System.out.println("DERROTA. Has agotado los " + PartidaAhorcado.MAX_INTENTOS + " intentos.");
            System.out.println("La palabra secreta era: " + partida.getPalabraSecreta());
        }
        else
        {
            System.out.println("Partida abandonada.");
        }
        System.out.println("=================================");

        scanner.close();
    }
}