package app.consola;

/** Utilidades de parseo compartidas por el menú de consola y las pruebas. */
public final class EntradaConsola {

    private EntradaConsola() {
    }

    public static int parseEntero(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe escribir un número entero.");
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("'" + texto + "' no es un número entero válido.");
        }
    }

    public static double parseDouble(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe escribir un número decimal.");
        }
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("'" + texto + "' no es un número decimal válido.");
        }
    }

    /** Devuelve -1 cuando la opción no es numérica o está fuera del rango. */
    public static int parseOpcion(String texto, int minimo, int maximo) {
        try {
            int valor = parseEntero(texto);
            return (valor >= minimo && valor <= maximo) ? valor : -1;
        } catch (IllegalArgumentException ex) {
            return -1;
        }
    }
}
