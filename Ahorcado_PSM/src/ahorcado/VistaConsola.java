package ahorcado;

public class VistaConsola
{
    public void mostrarAhorcado(int fallos)
    {
        System.out.println("  +---+");
        System.out.println("  |   |");

        if (fallos >= 1)
        {
            System.out.println("  O   |");
        }
        else
        {
            System.out.println("      |");
        }

        if (fallos == 2)
        {
            System.out.println("  |   |");
        }
        else if (fallos == 3)
        {
            System.out.println(" /|   |");
        }
        else if (fallos >= 4)
        {
            System.out.println(" /|\\  |");
        }
        else
        {
            System.out.println("      |");
        }

        if (fallos == 5)
        {
            System.out.println(" /    |");
        }
        else if (fallos >= 6)
        {
            System.out.println(" / \\  |");
        }
        else
        {
            System.out.println("      |");
        }

        System.out.println("      |");
        System.out.println("=========");
    }
}