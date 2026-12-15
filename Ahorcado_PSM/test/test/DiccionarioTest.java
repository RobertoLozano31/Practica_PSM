package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import ahorcado.Diccionario;

class DiccionarioTest
{
    @Test
    void testObtenerPalabraAleatoriaValida()
    {
        Diccionario diccionario = new Diccionario();
        String palabra = diccionario.obtenerPalabraAleatoria();

        assertNotNull(palabra, "La palabra no debe ser nula");
        assertFalse(palabra.isEmpty(), "La palabra no debe estar vacía");
        assertEquals(palabra.toUpperCase(), palabra, "La palabra debe estar en mayúsculas");
    }
}
