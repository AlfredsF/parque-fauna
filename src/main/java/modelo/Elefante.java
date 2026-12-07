package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Elefante extends Mamifero implements Caminante, Corredor {

    private static final String SONIDO = "¡Barritooo!";

    public Elefante(int id, String nombre, int edad, double peso, int energia,
                    String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void caminar() {
        realizarActividad(COSTO_CAMINAR, "camina");
    }

    @Override
    public void correr() {
        realizarActividad(COSTO_CORRER, "corre");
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
    public Elefante copia() {
        return new Elefante(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
