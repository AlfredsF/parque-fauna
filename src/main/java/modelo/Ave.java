package modelo;

/** Rama de aves. Aporta el atributo propio envergaduraAlas. */
public abstract class Ave extends Animal {

    private double envergaduraAlas;

    protected Ave(int id, String nombre, int edad, double peso,
                  int energia, String habitat, int cantidadAlimentos,
                  double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setEnvergaduraAlas(envergaduraAlas);
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }

    public double getEnvergaduraAlas() {
        return envergaduraAlas;
    }

    public void setEnvergaduraAlas(double envergaduraAlas) {
        if (!Double.isFinite(envergaduraAlas) || envergaduraAlas <= 0) {
            throw new IllegalArgumentException("La envergadura de alas debe ser mayor que cero.");
        }
        this.envergaduraAlas = envergaduraAlas;
    }
}
