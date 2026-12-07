package modelo;

import contratos.Trepador;
import contratos.Volador;

public class Tucan extends Ave implements Volador, Trepador {

    private static final String SONIDO = "¡Croac croac!";

    public Tucan(int id, String nombre, int edad, double peso, int energia,
                 String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void volar() {
        realizarActividad(COSTO_VOLAR, "vuela");
    }

    @Override
    public void trepar() {
        realizarActividad(COSTO_TREPAR, "trepa");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": " + SONIDO);
    }

    @Override
    public String getSonido() {
        return SONIDO;
    }

    @Override
    public Tucan copia() {
        return new Tucan(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
