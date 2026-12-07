package servicios;

import modelo.Aguila;
import modelo.Animal;
import modelo.Avestruz;
import modelo.Caballo;
import modelo.Cisne;
import modelo.Cocodrilo;
import modelo.Delfin;
import modelo.Elefante;
import modelo.Flamenco;
import modelo.Foca;
import modelo.Ganso;
import modelo.Guepardo;
import modelo.Hipopotamo;
import modelo.Jaguar;
import modelo.Koala;
import modelo.Mono;
import modelo.Murcielago;
import modelo.Nutria;
import modelo.Orca;
import modelo.Pato;
import modelo.Pelicano;
import modelo.Perro;
import modelo.Pinguino;
import modelo.Pulpo;
import modelo.Serpiente;
import modelo.Tiburon;
import modelo.TortugaTerrestre;
import modelo.Tucan;

import java.util.List;

/**
 * Catálogo único de las 27 especies. Centraliza la creación de animales
 * para que consola y JavaFX compartan las mismas reglas.
 */
public final class CatalogoEspecies {

    public enum TipoExtra {
        TEXTO, DECIMAL
    }

    public record EspecieInfo(String clase, String nombreVisible, String tipo,
                              String etiquetaExtra, TipoExtra tipoExtra, String valorExtraDefecto) {
    }

    private static final List<EspecieInfo> ESPECIES = List.of(
            new EspecieInfo("Pato", "Pato", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "0.80"),
            new EspecieInfo("Aguila", "Águila", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "1.80"),
            new EspecieInfo("Pinguino", "Pingüino", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "0.60"),
            new EspecieInfo("TortugaTerrestre", "Tortuga terrestre", "Reptil", "Temperatura corporal (°C)", TipoExtra.DECIMAL, "28.0"),
            new EspecieInfo("Delfin", "Delfín", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Liso"),
            new EspecieInfo("Ganso", "Ganso", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "1.40"),
            new EspecieInfo("Cisne", "Cisne", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "2.00"),
            new EspecieInfo("Foca", "Foca", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Corto"),
            new EspecieInfo("Elefante", "Elefante", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Escaso"),
            new EspecieInfo("Murcielago", "Murciélago", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Corto"),
            new EspecieInfo("Avestruz", "Avestruz", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "2.50"),
            new EspecieInfo("Tiburon", "Tiburón", "Pez", "Tipo de agua", TipoExtra.TEXTO, "Salada"),
            new EspecieInfo("Cocodrilo", "Cocodrilo", "Reptil", "Temperatura corporal (°C)", TipoExtra.DECIMAL, "30.0"),
            new EspecieInfo("Hipopotamo", "Hipopótamo", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Escaso"),
            new EspecieInfo("Flamenco", "Flamenco", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "1.50"),
            new EspecieInfo("Perro", "Perro", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Corto"),
            new EspecieInfo("Orca", "Orca", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Liso"),
            new EspecieInfo("Pelicano", "Pelícano", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "2.60"),
            new EspecieInfo("Mono", "Mono", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Largo"),
            new EspecieInfo("Jaguar", "Jaguar", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Corto"),
            new EspecieInfo("Guepardo", "Guepardo", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Manchado"),
            new EspecieInfo("Koala", "Koala", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Denso"),
            new EspecieInfo("Nutria", "Nutria", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Impermeable"),
            new EspecieInfo("Pulpo", "Pulpo", "Invertebrado", "Tipo de exoesqueleto", TipoExtra.TEXTO, "Quitinoso"),
            new EspecieInfo("Caballo", "Caballo", "Mamífero", "Tipo de pelaje", TipoExtra.TEXTO, "Corto"),
            new EspecieInfo("Tucan", "Tucán", "Ave", "Envergadura de alas (m)", TipoExtra.DECIMAL, "0.55"),
            new EspecieInfo("Serpiente", "Serpiente", "Reptil", "Temperatura corporal (°C)", TipoExtra.DECIMAL, "26.0")
    );

    private CatalogoEspecies() {
    }

    public static List<EspecieInfo> listar() {
        return ESPECIES;
    }

    public static EspecieInfo buscar(String clase) {
        for (EspecieInfo info : ESPECIES) {
            if (info.clase().equalsIgnoreCase(clase)) {
                return info;
            }
        }
        return null;
    }

    public static Animal crear(String clase, int id, String nombre, int edad, double peso,
                               int energia, String habitat, int cantidadAlimentos, String extra) {
        String clave = clase == null ? "" : clase.trim();
        String texto = texto(extra, "atributo adicional");
        double decimal = 0;
        if (requiereDecimal(clave)) {
            decimal = decimal(extra, "atributo adicional");
        }
        return switch (clave) {
            case "Pato" -> new Pato(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Aguila" -> new Aguila(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Pinguino" -> new Pinguino(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "TortugaTerrestre" -> new TortugaTerrestre(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Delfin" -> new Delfin(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Ganso" -> new Ganso(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Cisne" -> new Cisne(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Foca" -> new Foca(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Elefante" -> new Elefante(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Murcielago" -> new Murcielago(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Avestruz" -> new Avestruz(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Tiburon" -> new Tiburon(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Cocodrilo" -> new Cocodrilo(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Hipopotamo" -> new Hipopotamo(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Flamenco" -> new Flamenco(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Perro" -> new Perro(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Orca" -> new Orca(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Pelicano" -> new Pelicano(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Mono" -> new Mono(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Jaguar" -> new Jaguar(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Guepardo" -> new Guepardo(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Koala" -> new Koala(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Nutria" -> new Nutria(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Pulpo" -> new Pulpo(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Caballo" -> new Caballo(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, texto);
            case "Tucan" -> new Tucan(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            case "Serpiente" -> new Serpiente(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, decimal);
            default -> throw new IllegalArgumentException("Especie no reconocida: " + clase);
        };
    }

    private static boolean requiereDecimal(String clase) {
        EspecieInfo info = buscar(clase);
        return info != null && info.tipoExtra() == TipoExtra.DECIMAL;
    }

    private static String texto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
        return valor.trim();
    }

    private static double decimal(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
        try {
            return Double.parseDouble(valor.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser numérico.");
        }
    }
}
