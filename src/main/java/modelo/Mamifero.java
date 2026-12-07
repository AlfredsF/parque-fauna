package modelo;

import java.util.Objects;

/** Rama de animales mamíferos. Aporta el atributo propio tipoPelaje. */
public abstract class Mamifero extends Animal {

    private String tipoPelaje;

    protected Mamifero(int id, String nombre, int edad, double peso,
                       int energia, String habitat, int cantidadAlimentos,
                       String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoPelaje(tipoPelaje);
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public void setTipoPelaje(String tipoPelaje) {
        Objects.requireNonNull(tipoPelaje, "El tipo de pelaje no puede ser nulo.");
        String limpio = tipoPelaje.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El tipo de pelaje no puede estar vacío.");
        }
        this.tipoPelaje = limpio;
    }
}
