package app.consola;

import org.junit.jupiter.api.Test;
import servicios.ParqueFauna;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsolaTest {

    @Test
    void parseOpcionAceptaRangoYRechazaInvalidos() {
        assertEquals(0, EntradaConsola.parseOpcion("0", 0, 15));
        assertEquals(15, EntradaConsola.parseOpcion("15", 0, 15));
        assertEquals(-1, EntradaConsola.parseOpcion("16", 0, 15));
        assertEquals(-1, EntradaConsola.parseOpcion("-1", 0, 15));
        assertEquals(-1, EntradaConsola.parseOpcion("abc", 0, 15));
        assertEquals(-1, EntradaConsola.parseOpcion("", 0, 15));
    }

    @Test
    void parseEnteroYParseDoubleAceptanFormatosValidos() {
        assertEquals(42, EntradaConsola.parseEntero(" 42 "));
        assertEquals(1.5, EntradaConsola.parseDouble("1,5"));
        assertEquals(1.5, EntradaConsola.parseDouble("1.5"));
    }

    @Test
    void menuInformaOpcionInvalidaYVuelveAlMenuSinCerrarse() {
        ParqueFauna parque = new ParqueFauna();
        MenuConsola menu = new MenuConsola(parque, new Scanner("99\n0\n"));

        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            assertDoesNotThrow(menu::ejecutar);
        } finally {
            System.setOut(original);
        }

        String salida = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Opción inválida"));
        assertTrue(salida.contains("Sesión finalizada"));
    }

    @Test
    void menuTerminaConCeroSinErrores() {
        ParqueFauna parque = new ParqueFauna();
        MenuConsola menu = new MenuConsola(parque, new Scanner("0\n"));
        assertDoesNotThrow(menu::ejecutar);
    }
}
