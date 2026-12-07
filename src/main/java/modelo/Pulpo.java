package modelo;

import contratos.Buceador;
import contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    private static final String SONIDO = "Silencio acuático.";

    public Pulpo(int id, String nombre, int edad, double peso, int energia,
                 String habitat, int cantidadAlimentos, String tipoExoesqueleto) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoExoesqueleto);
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
    public Pulpo copia() {
        return new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoExoesqueleto());
    }
}
