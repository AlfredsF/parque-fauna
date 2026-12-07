package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Guepardo extends Mamifero implements Caminante, Corredor {

    private static final String SONIDO = "¡Chirrido agudo!";

    public Guepardo(int id, String nombre, int edad, double peso, int energia,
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
    public Guepardo copia() {
        return new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
