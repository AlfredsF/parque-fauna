package modelo;

import java.util.Objects;

/** Rama de peces. Aporta el atributo propio tipoAgua. */
public abstract class Pez extends Animal {

    private String tipoAgua;

    protected Pez(int id, String nombre, int edad, double peso,
                  int energia, String habitat, int cantidadAlimentos,
                  String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoAgua(tipoAgua);
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pez";
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        Objects.requireNonNull(tipoAgua, "El tipo de agua no puede ser nulo.");
        String limpio = tipoAgua.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El tipo de agua no puede estar vacío.");
        }
        this.tipoAgua = limpio;
    }
}
