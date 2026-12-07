package app.consola;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import modelo.Animal;
import servicios.CatalogoEspecies;
import servicios.Estadisticas;
import servicios.ParqueFauna;

import java.util.List;
import java.util.Scanner;

/** Menú interactivo por consola con Scanner y validación de entradas. */
public class MenuConsola {

    private static final String[] CAPACIDADES = {
            "Volador", "Nadador", "Caminante", "Trepador", "Corredor", "Buceador"
    };

    private final ParqueFauna parque;
    private final Scanner scanner;
    private boolean salir;

    public MenuConsola(ParqueFauna parque, Scanner scanner) {
        this.parque = parque;
        this.scanner = scanner;
    }

    public void ejecutar() {
        System.out.println("=================================================");
        System.out.println("   SISTEMA DE GESTIÓN DE UN PARQUE DE FAUNA");
        System.out.println("=================================================");
        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion(0, 15);
            if (salir) {
                break;
            }
            switch (opcion) {
                case 1 -> registrarAnimal();
                case 2 -> mostrarTodos();
                case 3 -> buscarPorId();
                case 4 -> buscarPorNombre();
                case 5 -> modificarAnimal();
                case 6 -> eliminarAnimal();
                case 7 -> escucharSonidos();
                case 8 -> clasificarPorTipo();
                case 9 -> clasificarPorCapacidad();
                case 10 -> ejecutarActividad();
                case 11 -> alimentarAnimal();
                case 12 -> descansarAnimal();
                case 13 -> duplicarAnimal();
                case 14 -> mostrarVariasCapacidades();
                case 15 -> mostrarEstadisticas();
                case 0 -> salir = true;
                default -> {
                    // leerOpcion ya informó el motivo; se regresa al menú.
                }
            }
        }
        System.out.println("Sesión finalizada. ¡Hasta pronto!");
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("--- MENÚ PRINCIPAL ---");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar información de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println("0. Salir");
    }

    private void registrarAnimal() {
        List<CatalogoEspecies.EspecieInfo> especies = CatalogoEspecies.listar();
        System.out.println("\n--- ESPECIES DISPONIBLES ---");
        for (int i = 0; i < especies.size(); i++) {
            CatalogoEspecies.EspecieInfo info = especies.get(i);
            System.out.printf("%2d. %-20s (%s)%n", i + 1, info.nombreVisible(), info.tipo());
        }
        int seleccion = leerOpcion(0, especies.size());
        if (salir || seleccion == 0) {
            return;
        }
        CatalogoEspecies.EspecieInfo info = especies.get(seleccion - 1);

        try {
            int id = leerEntero("ID (entero positivo): ");
            String nombre = leerTexto("Nombre: ");
            int edad = leerEntero("Edad (años): ");
            double peso = leerDouble("Peso (kg): ");
            int energia = leerEntero("Energía inicial (0-100): ");
            String habitat = leerTexto("Hábitat: ");
            int cantidadAlimentos = leerEntero("Cantidad de alimentos: ");
            String extra = leerTexto(info.etiquetaExtra() + " [" + info.valorExtraDefecto() + "]: ");
            if (extra.isEmpty()) {
                extra = info.valorExtraDefecto();
            }
            Animal animal = CatalogoEspecies.crear(info.clase(), id, nombre, edad, peso,
                    energia, habitat, cantidadAlimentos, extra);
            if (parque.registrar(animal)) {
                System.out.println("Registro exitoso: " + animal);
            } else {
                System.out.println("Registro rechazado: el ID " + id + " ya está registrado.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Registro rechazado: " + ex.getMessage());
        }
    }

    private void mostrarTodos() {
        List<Animal> animales = parque.listarAnimales();
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal animal : animales) {
            animal.mostrarInformacion();
            System.out.println("Capacidades: " + String.join(", ", ParqueFauna.capacidadesDe(animal)));
        }
    }

    private void buscarPorId() {
        int id = leerEntero("ID a buscar: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ID " + id + ".");
            return;
        }
        animal.mostrarInformacion();
        System.out.println("Capacidades: " + String.join(", ", ParqueFauna.capacidadesDe(animal)));
    }

    private void buscarPorNombre() {
        String nombre = leerTexto("Nombre o parte del nombre: ");
        List<Animal> encontrados = parque.buscarPorNombre(nombre);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron animales con ese nombre.");
            return;
        }
        imprimirLista(encontrados);
    }

    private void modificarAnimal() {
        int id = leerEntero("ID del animal a modificar: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ID " + id + ".");
            return;
        }
        try {
            String nombre = leerTexto("Nuevo nombre [" + animal.getNombre() + "]: ");
            int edad = leerEntero("Nueva edad [" + animal.getEdad() + "]: ");
            double peso = leerDouble("Nuevo peso [" + animal.getPeso() + "]: ");
            String habitat = leerTexto("Nuevo hábitat [" + animal.getHabitat() + "]: ");
            if (parque.modificar(id, nombre, edad, peso, habitat)) {
                System.out.println("Información actualizada correctamente.");
            } else {
                System.out.println("No se pudo modificar: datos inválidos.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("No se pudo modificar: " + ex.getMessage());
        }
    }

    private void eliminarAnimal() {
        int id = leerEntero("ID del animal a eliminar: ");
        if (parque.eliminar(id)) {
            System.out.println("Animal con ID " + id + " eliminado de todas las colecciones.");
        } else {
            System.out.println("No existe un animal con ID " + id + ".");
        }
    }

    private void escucharSonidos() {
        List<Animal> animales = parque.listarAnimales();
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal animal : animales) {
            animal.emitirSonido();
        }
    }

    private void clasificarPorTipo() {
        System.out.println("\n--- TIPOS ---");
        System.out.println("1. Mamífero");
        System.out.println("2. Ave");
        System.out.println("3. Reptil");
        System.out.println("4. Pez");
        System.out.println("5. Invertebrado");
        System.out.println("0. Regresar");
        int opcion = leerOpcion(0, 5);
        if (opcion <= 0) {
            return;
        }
        String[] tipos = {"Mamífero", "Ave", "Reptil", "Pez", "Invertebrado"};
        List<Animal> lista = parque.clasificarPorTipo(tipos[opcion - 1]);
        System.out.println("Animales de tipo " + tipos[opcion - 1] + ":");
        imprimirLista(lista);
    }

    private void clasificarPorCapacidad() {
        int opcion = leerSubmenuCapacidades();
        if (opcion <= 0) {
            return;
        }
        String capacidad = CAPACIDADES[opcion - 1];
        System.out.println("Animales con capacidad " + capacidad + ":");
        imprimirLista(parque.clasificarPorCapacidad(capacidad));
    }

    private void ejecutarActividad() {
        int opcion = leerSubmenuCapacidades();
        if (opcion <= 0) {
            return;
        }
        String capacidad = CAPACIDADES[opcion - 1];
        int id = leerEntero("ID del animal: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ID " + id + ".");
            return;
        }
        if (!ParqueFauna.capacidadesDe(animal).contains(capacidad)) {
            System.out.println(animal.getNombre() + " no soporta la capacidad " + capacidad + ".");
            return;
        }
        System.out.println("Energía anterior: " + animal.getEnergia());
        switch (capacidad) {
            case "Volador" -> ((Volador) animal).volar();
            case "Nadador" -> ((Nadador) animal).nadar();
            case "Caminante" -> ((Caminante) animal).caminar();
            case "Trepador" -> ((Trepador) animal).trepar();
            case "Corredor" -> ((Corredor) animal).correr();
            case "Buceador" -> ((Buceador) animal).bucear();
            default -> System.out.println("Capacidad no reconocida.");
        }
        System.out.println("Energía posterior: " + animal.getEnergia());
    }

    private void alimentarAnimal() {
        int id = leerEntero("ID del animal a alimentar: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ID " + id + ".");
            return;
        }
        try {
            if (preguntarSiNo("¿Desea indicar una cantidad de alimento?")) {
                int cantidad = leerEntero("Cantidad de unidades: ");
                animal.alimentar(cantidad);
            } else {
                animal.alimentar();
            }
            System.out.println(animal.getNombre() + " fue alimentado. Energía: " + animal.getEnergia()
                    + "/100. Alimentaciones: " + animal.getCantidadAlimentos());
        } catch (IllegalArgumentException ex) {
            System.out.println("Alimentación rechazada: " + ex.getMessage());
        }
    }

    private void descansarAnimal() {
        int id = leerEntero("ID del animal que descansará: ");
        Animal animal = parque.buscarPorId(id);
        if (animal == null) {
            System.out.println("No existe un animal con ID " + id + ".");
            return;
        }
        try {
            if (preguntarSiNo("¿Desea indicar los minutos de descanso?")) {
                int minutos = leerEntero("Minutos: ");
                animal.descansar(minutos);
            } else {
                animal.descansar();
            }
            System.out.println(animal.getNombre() + " descansó. Energía: " + animal.getEnergia() + "/100.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Descanso rechazado: " + ex.getMessage());
        }
    }

    private void duplicarAnimal() {
        int id = leerEntero("ID del animal a duplicar: ");
        Animal copia = parque.duplicar(id);
        if (copia == null) {
            System.out.println("No se pudo duplicar: el ID " + id + " no existe.");
            return;
        }
        System.out.println("Copia creada con nuevo ID: " + copia);
        System.out.println("La copia es un objeto independiente del original.");
    }

    private void mostrarVariasCapacidades() {
        List<Animal> lista = parque.animalesConVariasCapacidades();
        if (lista.isEmpty()) {
            System.out.println("No hay animales con dos o más capacidades.");
            return;
        }
        for (Animal animal : lista) {
            System.out.println(animal + " -> " + String.join(", ", ParqueFauna.capacidadesDe(animal)));
        }
    }

    private void mostrarEstadisticas() {
        Estadisticas estadisticas = parque.calcularEstadisticas();
        System.out.println("\n--- ESTADÍSTICAS ---");
        System.out.println(estadisticas.resumen());
    }

    private int leerSubmenuCapacidades() {
        System.out.println("\n--- CAPACIDADES ---");
        for (int i = 0; i < CAPACIDADES.length; i++) {
            System.out.println((i + 1) + ". " + CAPACIDADES[i]);
        }
        System.out.println("0. Regresar");
        return leerOpcion(0, CAPACIDADES.length);
    }

    private void imprimirLista(List<Animal> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay animales en esta categoría.");
            return;
        }
        for (Animal animal : lista) {
            System.out.println(animal + " | " + String.join(", ", ParqueFauna.capacidadesDe(animal)));
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        if (!scanner.hasNextLine()) {
            salir = true;
            return "";
        }
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (salir) {
                return 0;
            }
            try {
                return EntradaConsola.parseEntero(texto);
            } catch (IllegalArgumentException ex) {
                System.out.println("Entrada inválida: " + ex.getMessage());
            }
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (salir) {
                return 0;
            }
            try {
                return EntradaConsola.parseDouble(texto);
            } catch (IllegalArgumentException ex) {
                System.out.println("Entrada inválida: " + ex.getMessage());
            }
        }
    }

    private int leerOpcion(int minimo, int maximo) {
        String texto = leerTexto("Seleccione una opción: ");
        if (salir) {
            return -1;
        }
        int opcion = EntradaConsola.parseOpcion(texto, minimo, maximo);
        if (opcion == -1) {
            System.out.println("Opción inválida. Se regresa al menú.");
        }
        return opcion;
    }

    private boolean preguntarSiNo(String mensaje) {
        String respuesta = leerTexto(mensaje + " (s/n): ");
        return respuesta.equalsIgnoreCase("s")
                || respuesta.equalsIgnoreCase("si")
                || respuesta.equalsIgnoreCase("sí");
    }
}
