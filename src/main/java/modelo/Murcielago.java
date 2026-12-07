package modelo;

import contratos.Volador;

public class Murcielago extends Mamifero implements Volador {

    private static final String SONIDO = "¡Chirp chirp! (ultrasonido)";

    public Murcielago(int id, String nombre, int edad, double peso, int energia,
                      String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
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
    public Murcielago copia() {
        return new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
