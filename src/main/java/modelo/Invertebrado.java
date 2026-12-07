package modelo;

import java.util.Objects;

/** Rama de invertebrados. Aporta el atributo propio tipoExoesqueleto. */
public abstract class Invertebrado extends Animal {

    private String tipoExoesqueleto;

    protected Invertebrado(int id, String nombre, int edad, double peso,
                           int energia, String habitat, int cantidadAlimentos,
                           String tipoExoesqueleto) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoExoesqueleto(tipoExoesqueleto);
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Invertebrado";
    }

    public String getTipoExoesqueleto() {
        return tipoExoesqueleto;
    }

    public void setTipoExoesqueleto(String tipoExoesqueleto) {
        Objects.requireNonNull(tipoExoesqueleto, "El tipo de exoesqueleto no puede ser nulo.");
        String limpio = tipoExoesqueleto.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El tipo de exoesqueleto no puede estar vacío.");
        }
        this.tipoExoesqueleto = limpio;
    }
}
