package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Avestruz extends Ave implements Caminante, Corredor {

    private static final String SONIDO = "¡Boom boom!";

    public Avestruz(int id, String nombre, int edad, double peso, int energia,
                    String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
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
    public Avestruz copia() {
        return new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }
}
