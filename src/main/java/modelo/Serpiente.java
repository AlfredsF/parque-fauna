package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Serpiente extends Reptil implements Caminante, Trepador {

    private static final String SONIDO = "¡Sssssss!";

    public Serpiente(int id, String nombre, int edad, double peso, int energia,
                     String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        realizarActividad(COSTO_CAMINAR, "se desplaza");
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
    public Serpiente copia() {
        return new Serpiente(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }
}
