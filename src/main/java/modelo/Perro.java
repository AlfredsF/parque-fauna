package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Perro extends Mamifero implements Caminante, Corredor {

    private static final String SONIDO = "¡Guau guau!";

    public Perro(int id, String nombre, int edad, double peso, int energia,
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
    public Perro copia() {
        return new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
