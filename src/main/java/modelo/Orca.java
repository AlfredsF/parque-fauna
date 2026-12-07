package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Orca extends Mamifero implements Nadador, Buceador {

    private static final String SONIDO = "¡Eee-ooo!";

    public Orca(int id, String nombre, int edad, double peso, int energia,
                String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void nadar() {
        realizarActividad(COSTO_NADAR, "nada");
    }

    @Override
    public void bucear() {
        realizarActividad(COSTO_BUCEAR, "bucea");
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
    public Orca copia() {
        return new Orca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
