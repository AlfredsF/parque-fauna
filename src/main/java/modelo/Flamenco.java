package modelo;

import contratos.Caminante;
import contratos.Volador;

public class Flamenco extends Ave implements Volador, Caminante {

    private static final String SONIDO = "¡Graznido!";

    public Flamenco(int id, String nombre, int edad, double peso, int energia,
                    String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void volar() {
        realizarActividad(COSTO_VOLAR, "vuela");
    }

    @Override
    public void caminar() {
        realizarActividad(COSTO_CAMINAR, "camina");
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
    public Flamenco copia() {
        return new Flamenco(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
