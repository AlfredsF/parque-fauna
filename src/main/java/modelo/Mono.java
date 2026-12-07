package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Mono extends Mamifero implements Caminante, Trepador {

    private static final String SONIDO = "¡U-u-u-ah-ah!";

    public Mono(int id, String nombre, int edad, double peso, int energia,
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
    public Mono copia() {
        return new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
