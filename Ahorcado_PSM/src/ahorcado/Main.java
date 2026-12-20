package ahorcado;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        VistaConsola vista = new VistaConsola();

        System.out.println("=== JUEGO DEL AHORCADO (v1.1) ===");
        System.out.println("1. Un jugador (contra el sistema)");
        System.out.println("2. Dos jugadores (alternando roles)");

        String opcion = "";
        while (!opcion.equals("1") && !opcion.equals("2"))
        {
            System.out.print("Elige una opción (1 o 2): ");
            opcion = scanner.nextLine().trim();
        }

        if (opcion.equals("1"))
        {
            Diccionario diccionario = new Diccionario();
            String palabra = diccionario.obtenerPalabraAleatoria();
            PartidaAhorcado partida = new PartidaAhorcado(palabra);
            boolean abandonada = jugarPartida(scanner, partida, vista);

            System.out.println("\n=================================");
            if (abandonada)
            {
                System.out.println("Partida abandonada.");
            }
            else if (partida.estaGanada())
            {
                System.out.println("¡VICTORIA! Has adivinado la palabra: " + partida.getPalabraSecreta());
            }
            else
            {
                System.out.println("DERROTA. Has agotado los " + PartidaAhorcado.MAX_INTENTOS + " intentos.");
                System.out.println("La palabra secreta era: " + partida.getPalabraSecreta());
            }
            System.out.println("=================================");
        }
        else
        {
            SerieAhorcado serie = new SerieAhorcado();
            boolean continuar = true;

            while (continuar)
            {
                int proponedor = serie.getProponedorActual();
                int adivinador = serie.getAdivinadorActual();

                System.out.println("\n--- PARTIDA " + (serie.getPartidasJugadas() + 1) + " ---");
                System.out.println("Propone palabra: Jugador " + proponedor
                        + " | Adivina: Jugador " + adivinador);

                String palabra = pedirPalabraSecreta(scanner, proponedor, adivinador);
                PartidaAhorcado partida = new PartidaAhorcado(palabra);
                boolean abandonada = jugarPartida(scanner, partida, vista);

                System.out.println("\n=================================");
                if (abandonada)
                {
                    System.out.println("Partida abandonada.");
                    continuar = false;
                }
                else if (partida.estaGanada())
                {
                    System.out.println("¡Punto para el Jugador " + adivinador
                            + "! Ha adivinado: " + partida.getPalabraSecreta());
                }
                else
                {
                    System.out.println("¡Punto para el Jugador " + proponedor
                            + "! La palabra era: " + partida.getPalabraSecreta());
                }
                System.out.println("=================================");

                if (continuar)
                {
                    System.out.print("¿Jugar otra partida cambiando roles? (s/n): ");
                    String respuesta = scanner.nextLine().trim();

                    if (respuesta.equalsIgnoreCase("s"))
                    {
                        serie.alternarRoles();
                    }
                    else
                    {
                        continuar = false;
                    }
                }
            }
        }

        scanner.close();
    }

    private static String pedirPalabraSecreta(Scanner scanner, int numProponedor, int numAdivinador)
    {
        String palabra = "";
        boolean valida = false;

        while (!valida)
        {
            System.out.print("Jugador " + numProponedor + ", introduce la palabra secreta (solo letras): ");
            palabra = scanner.nextLine().trim();

            if (esPalabraValida(palabra))
            {
                valida = true;
            }
            else
            {
                System.out.println("Palabra no válida. Escribe solo letras, sin espacios ni números.");
            }
        }

        for (int i = 0; i < 40; i++)
        {
            System.out.println();
        }

        System.out.println("Pantalla limpiada. Turno de adivinar del Jugador " + numAdivinador + ".");
        return palabra;
    }

    private static boolean esPalabraValida(String palabra)
    {
        if (palabra.length() == 0)
        {
            return false;
        }

        for (int i = 0; i < palabra.length(); i++)
        {
            if (!Character.isLetter(palabra.charAt(i)))
            {
                return false;
            }
        }

        return true;
    }

    private static boolean jugarPartida(Scanner scanner, PartidaAhorcado partida, VistaConsola vista)
    {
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

        return salir;
    }
}