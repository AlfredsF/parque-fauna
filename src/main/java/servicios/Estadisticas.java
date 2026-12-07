package servicios;

import modelo.Animal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Resultado inmutable de las estadísticas del parque. */
public final class Estadisticas {

    private final int total;
    private final List<String> tipos;
    private final List<String> especies;
    private final List<String> capacidades;
    private final int unaCapacidad;
    private final int dosCapacidades;
    private final int tresOMasCapacidades;
    private final double promedioEdad;
    private final double promedioPeso;
    private final double promedioEnergia;
    private final List<Animal> mayorPeso;
    private final List<Animal> mayorEdad;
    private final List<Animal> energiaBaja;
    private final int totalAlimentaciones;

    public Estadisticas(List<Animal> animales) {
        this.total = animales.size();

        List<String> tiposTmp = new ArrayList<>();
        List<String> especiesTmp = new ArrayList<>();
        List<String> capacidadesTmp = new ArrayList<>();
        int una = 0;
        int dos = 0;
        int tres = 0;
        long sumaEdad = 0;
        double sumaPeso = 0;
        long sumaEnergia = 0;
        int alimentaciones = 0;
        List<Animal> bajos = new ArrayList<>();

        for (Animal animal : animales) {
            String tipo = animal.obtenerTipoAnimal();
            String especie = animal.getClass().getSimpleName();
            if (!tiposTmp.contains(tipo)) {
                tiposTmp.add(tipo);
            }
            if (!especiesTmp.contains(especie)) {
                especiesTmp.add(especie);
            }

            int cantidadCapacidades = ParqueFauna.capacidadesDe(animal).size();
            if (cantidadCapacidades == 1) {
                una++;
            } else if (cantidadCapacidades == 2) {
                dos++;
            } else if (cantidadCapacidades >= 3) {
                tres++;
            }

            sumaEdad += animal.getEdad();
            sumaPeso += animal.getPeso();
            sumaEnergia += animal.getEnergia();
            alimentaciones += animal.getCantidadAlimentos();
            if (animal.getEnergia() < 20) {
                bajos.add(animal);
            }
        }

        this.unaCapacidad = una;
        this.dosCapacidades = dos;
        this.tresOMasCapacidades = tres;
        this.promedioEdad = total == 0 ? 0 : (double) sumaEdad / total;
        this.promedioPeso = total == 0 ? 0 : sumaPeso / total;
        this.promedioEnergia = total == 0 ? 0 : (double) sumaEnergia / total;
        this.totalAlimentaciones = alimentaciones;
        this.energiaBaja = Collections.unmodifiableList(bajos);
        this.mayorPeso = Collections.unmodifiableList(mayores(animales, true));
        this.mayorEdad = Collections.unmodifiableList(mayores(animales, false));

        List<String> tiposResumen = new ArrayList<>();
        for (String tipo : tiposTmp) {
            tiposResumen.add(tipo + ": " + contarPorTipo(animales, tipo));
        }
        this.tipos = Collections.unmodifiableList(tiposResumen);

        List<String> especiesResumen = new ArrayList<>();
        for (String especie : especiesTmp) {
            especiesResumen.add(especie + ": " + contarPorEspecie(animales, especie));
        }
        this.especies = Collections.unmodifiableList(especiesResumen);

        List<String> capacidadesResumen = new ArrayList<>();
        for (String capacidad : ParqueFauna.CAPACIDADES) {
            int conteo = 0;
            for (Animal animal : animales) {
                if (ParqueFauna.capacidadesDe(animal).contains(capacidad)) {
                    conteo++;
                }
            }
            capacidadesResumen.add(capacidad + ": " + conteo);
        }
        this.capacidades = Collections.unmodifiableList(capacidadesResumen);
    }

    private static List<Animal> mayores(List<Animal> animales, boolean porPeso) {
        List<Animal> resultado = new ArrayList<>();
        if (animales.isEmpty()) {
            return resultado;
        }
        double maxPeso = Double.NEGATIVE_INFINITY;
        int maxEdad = Integer.MIN_VALUE;
        for (Animal animal : animales) {
            if (porPeso) {
                maxPeso = Math.max(maxPeso, animal.getPeso());
            } else {
                maxEdad = Math.max(maxEdad, animal.getEdad());
            }
        }
        for (Animal animal : animales) {
            boolean coincide = porPeso
                    ? Math.abs(animal.getPeso() - maxPeso) < 0.000001
                    : animal.getEdad() == maxEdad;
            if (coincide) {
                resultado.add(animal);
            }
        }
        return resultado;
    }

    private static int contarPorTipo(List<Animal> animales, String tipo) {
        int conteo = 0;
        for (Animal animal : animales) {
            if (animal.obtenerTipoAnimal().equals(tipo)) {
                conteo++;
            }
        }
        return conteo;
    }

    private static int contarPorEspecie(List<Animal> animales, String especie) {
        int conteo = 0;
        for (Animal animal : animales) {
            if (animal.getClass().getSimpleName().equals(especie)) {
                conteo++;
            }
        }
        return conteo;
    }

    public int getTotal() {
        return total;
    }

    public List<String> getTipos() {
        return tipos;
    }

    public List<String> getEspecies() {
        return especies;
    }

    public List<String> getCapacidades() {
        return capacidades;
    }

    public int getUnaCapacidad() {
        return unaCapacidad;
    }

    public int getDosCapacidades() {
        return dosCapacidades;
    }

    public int getTresOMasCapacidades() {
        return tresOMasCapacidades;
    }

    public double getPromedioEdad() {
        return promedioEdad;
    }

    public double getPromedioPeso() {
        return promedioPeso;
    }

    public double getPromedioEnergia() {
        return promedioEnergia;
    }

    public List<Animal> getMayorPeso() {
        return mayorPeso;
    }

    public List<Animal> getMayorEdad() {
        return mayorEdad;
    }

    public List<Animal> getEnergiaBaja() {
        return energiaBaja;
    }

    public int getTotalAlimentaciones() {
        return totalAlimentaciones;
    }

    public String resumen() {
        if (total == 0) {
            return "No hay animales registrados. Registre al menos uno para calcular estadísticas.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Total de animales: ").append(total).append('\n');
        sb.append("Animales por tipo: ").append(String.join(" | ", tipos)).append('\n');
        sb.append("Animales por especie: ").append(String.join(" | ", especies)).append('\n');
        sb.append("Animales por capacidad: ").append(String.join(" | ", capacidades)).append('\n');
        sb.append("Con exactamente 1 capacidad: ").append(unaCapacidad).append('\n');
        sb.append("Con exactamente 2 capacidades: ").append(dosCapacidades).append('\n');
        sb.append("Con 3 o más capacidades: ").append(tresOMasCapacidades).append('\n');
        sb.append(String.format(Locale.getDefault(), "Promedio de edad: %.2f años%n", promedioEdad));
        sb.append(String.format(Locale.getDefault(), "Promedio de peso: %.2f kg%n", promedioPeso));
        sb.append(String.format(Locale.getDefault(), "Promedio de energía: %.2f%n", promedioEnergia));
        sb.append("Mayor peso: ").append(describir(mayorPeso)).append('\n');
        sb.append("Mayor edad: ").append(describir(mayorEdad)).append('\n');
        sb.append("Energía inferior a 20: ").append(describir(energiaBaja)).append('\n');
        sb.append("Total de alimentaciones: ").append(totalAlimentaciones);
        return sb.toString();
    }

    private static String describir(List<Animal> animales) {
        if (animales.isEmpty()) {
            return "ninguno";
        }
        List<String> textos = new ArrayList<>();
        for (Animal animal : animales) {
            textos.add(animal.toString());
        }
        return String.join(", ", textos);
    }
}
