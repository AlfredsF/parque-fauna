package modelo;

import contratos.Caminante;

public class TortugaTerrestre extends Reptil implements Caminante {

    private static final String SONIDO = "Un suave siseo.";

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia,
                            String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        realizarActividad(COSTO_CAMINAR, "camina lentamente");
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
    public TortugaTerrestre copia() {
        return new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(),
                getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }
}
