package modelo;

import contratos.Volador;

public class Aguila extends Ave implements Volador {

    private static final String SONIDO = "¡Kreee!";

    public Aguila(int id, String nombre, int edad, double peso, int energia,
                  String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void volar() {
        realizarActividad(COSTO_VOLAR, "vuela");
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
    public Aguila copia() {
        return new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
