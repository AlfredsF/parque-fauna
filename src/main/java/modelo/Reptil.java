package modelo;

/** Rama de reptiles. Aporta el atributo propio temperaturaCorporal. */
public abstract class Reptil extends Animal {

    private double temperaturaCorporal;

    protected Reptil(int id, String nombre, int edad, double peso,
                     int energia, String habitat, int cantidadAlimentos,
                     double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTemperaturaCorporal(temperaturaCorporal);
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }

    public double getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public void setTemperaturaCorporal(double temperaturaCorporal) {
        if (!Double.isFinite(temperaturaCorporal)) {
            throw new IllegalArgumentException("La temperatura corporal debe ser un número válido.");
        }
        this.temperaturaCorporal = temperaturaCorporal;
    }
}
