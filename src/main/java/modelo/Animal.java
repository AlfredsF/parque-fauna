package modelo;

import java.util.Locale;
import java.util.Objects;

/**
 * Clase base abstracta de todos los animales del parque.
 * Concentra los atributos comunes, las validaciones y las reglas de energía.
 */
public abstract class Animal {

    public static final int ENERGIA_MINIMA = 0;
    public static final int ENERGIA_MAXIMA = 100;

    public static final int COSTO_VOLAR = 15;
    public static final int COSTO_NADAR = 10;
    public static final int COSTO_CAMINAR = 5;
    public static final int COSTO_TREPAR = 12;
    public static final int COSTO_CORRER = 20;
    public static final int COSTO_BUCEAR = 18;

    public static final int ENERGIA_ALIMENTAR = 20;
    public static final int ENERGIA_POR_UNIDAD_ALIMENTO = 5;
    public static final int ENERGIA_DESCANSAR = 10;

    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    /** Constructor con energía inicial máxima y contador de alimentos en cero. */
    protected Animal(int id, String nombre, int edad, double peso, String habitat) {
        this(id, nombre, edad, peso, ENERGIA_MAXIMA, habitat, 0);
    }

    /** Constructor completo con validación de todos los atributos. */
    protected Animal(int id, String nombre, int edad, double peso,
                     int energia, String habitat, int cantidadAlimentos) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        setCantidadAlimentos(cantidadAlimentos);
    }

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    /** Copia profunda e independiente. Cada subclase concreta usa retorno covariante. */
    public abstract Animal copia();

    /** Texto del sonido, útil para la interfaz gráfica. */
    public abstract String getSonido();

    public void mostrarInformacion() {
        System.out.println("----------------------------------------------");
        System.out.println("ID: " + id + " | Nombre: " + nombre);
        System.out.println("Especie: " + getClass().getSimpleName() + " | Tipo: " + obtenerTipoAnimal());
        System.out.println("Edad: " + edad + " años | Peso: " + String.format(Locale.getDefault(), "%.2f", peso) + " kg");
        System.out.println("Energía: " + energia + "/100 | Hábitat: " + habitat);
        System.out.println("Alimentaciones: " + cantidadAlimentos);
    }

    public void descansar() {
        setEnergia(limitarEnergia((long) energia + ENERGIA_DESCANSAR));
    }

    public void descansar(int minutos) {
        if (minutos <= 0) {
            throw new IllegalArgumentException("Los minutos deben ser mayores que cero.");
        }
        setEnergia(limitarEnergia((long) energia + minutos));
    }

    public void alimentar() {
        setEnergia(limitarEnergia((long) energia + ENERGIA_ALIMENTAR));
        cantidadAlimentos++;
    }

    public void alimentar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de alimento debe ser mayor que cero.");
        }
        long incremento = (long) ENERGIA_POR_UNIDAD_ALIMENTO * cantidad;
        setEnergia(limitarEnergia((long) energia + incremento));
        cantidadAlimentos++;
    }

    /**
     * Intenta pagar el costo de una actividad.
     *
     * @return true si había energía suficiente y se descontó; false si no se modificó.
     */
    protected boolean consumirEnergia(int costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo de energía no puede ser negativo.");
        }
        if (energia < costo) {
            return false;
        }
        setEnergia(energia - costo);
        return true;
    }

    public boolean tieneEnergia(int costo) {
        return energia >= costo;
    }

    /**
     * Variante silenciosa usada por la interfaz gráfica, que muestra el resultado
     * con sus propios diálogos. Mantiene la misma regla de energía.
     */
    public boolean ejecutarActividad(int costo) {
        return consumirEnergia(costo);
    }

    /** Ejecuta una actividad mostrando la energía anterior y posterior, o el rechazo. */
    protected void realizarActividad(int costo, String verbo) {
        int energiaAnterior = energia;
        if (consumirEnergia(costo)) {
            System.out.println(nombre + " " + verbo + ". Energía: "
                    + energiaAnterior + " -> " + energia + ".");
        } else {
            System.out.println(nombre + " no tiene energía suficiente para " + verbo
                    + " (energía actual: " + energiaAnterior + ", costo: " + costo + ").");
        }
    }

    protected static int limitarEnergia(long valor) {
        if (valor < ENERGIA_MINIMA) {
            return ENERGIA_MINIMA;
        }
        if (valor > ENERGIA_MAXIMA) {
            return ENERGIA_MAXIMA;
        }
        return (int) valor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un entero positivo.");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Objects.requireNonNull(nombre, "El nombre no puede ser nulo.");
        String limpio = nombre.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = limpio;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (!Double.isFinite(peso) || peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser un número mayor que cero.");
        }
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if (energia < ENERGIA_MINIMA || energia > ENERGIA_MAXIMA) {
            throw new IllegalArgumentException("La energía debe estar entre 0 y 100.");
        }
        this.energia = energia;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        Objects.requireNonNull(habitat, "El hábitat no puede ser nulo.");
        String limpio = habitat.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El hábitat no puede estar vacío.");
        }
        this.habitat = limpio;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0) {
            throw new IllegalArgumentException("La cantidad de alimentos no puede ser negativa.");
        }
        this.cantidadAlimentos = cantidadAlimentos;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Animal animal = (Animal) otro;
        return id == animal.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "#" + id + " " + nombre + " (" + getClass().getSimpleName() + ")";
    }
}
