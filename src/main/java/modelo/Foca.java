package modelo;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Nadador;

public class Foca extends Mamifero implements Nadador, Caminante, Buceador {

    private static final String SONIDO = "¡Arf arf!";

    public Foca(int id, String nombre, int edad, double peso, int energia,
                String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void nadar() {
        realizarActividad(COSTO_NADAR, "nada");
    }

    @Override
    public void caminar() {
        realizarActividad(COSTO_CAMINAR, "se desplaza");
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
    public Foca copia() {
        return new Foca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }
}
