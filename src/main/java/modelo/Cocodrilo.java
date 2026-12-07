package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Cocodrilo extends Reptil implements Nadador, Caminante, Buceador {

    private static final String SONIDO = "¡Grrr splassh!";

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia,
                     String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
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
    public Cocodrilo copia() {
        return new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }
}
