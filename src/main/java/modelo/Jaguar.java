package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;

public class Jaguar extends Mamifero implements Nadador, Caminante, Trepador, Corredor {

    private static final String SONIDO = "¡Rugido profundo!";

    public Jaguar(int id, String nombre, int edad, double peso, int energia,
                  String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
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
    public void trepar() {
        realizarActividad(COSTO_TREPAR, "trepa");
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
    public Jaguar copia() {
        return new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
