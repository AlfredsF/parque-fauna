package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Koala extends Mamifero implements Caminante, Trepador {

    private static final String SONIDO = "¡Gruñido grave!";

    public Koala(int id, String nombre, int edad, double peso, int energia,
                 String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void caminar() {
        realizarActividad(COSTO_CAMINAR, "camina");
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
    public Koala copia() {
        return new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
