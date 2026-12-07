package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Volador;

public class Cisne extends Ave implements Volador, Nadador, Caminante {

    private static final String SONIDO = "¡Hooonk!";

    public Cisne(int id, String nombre, int edad, double peso, int energia,
                 String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void volar() {
        realizarActividad(COSTO_VOLAR, "vuela");
    }

    @Override
    public void nadar() {
        realizarActividad(COSTO_NADAR, "nada");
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
    public Cisne copia() {
        return new Cisne(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
