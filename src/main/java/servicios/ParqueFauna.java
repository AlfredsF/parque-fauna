package servicios;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import modelo.Animal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio central del parque. Mantiene sincronizadas las colecciones
 * generales y las colecciones por capacidad.
 */
public class ParqueFauna {

    public static final List<String> CAPACIDADES = List.of(
            "Volador", "Nadador", "Caminante", "Trepador", "Corredor", "Buceador");

    private final ArrayList<Animal> animales = new ArrayList<>();
    private final HashMap<Integer, Animal> animalesPorId = new HashMap<>();

    private final ArrayList<Volador> voladores = new ArrayList<>();
    private final ArrayList<Nadador> nadadores = new ArrayList<>();
    private final ArrayList<Caminante> caminantes = new ArrayList<>();
    private final ArrayList<Trepador> trepadores = new ArrayList<>();
    private final ArrayList<Corredor> corredores = new ArrayList<>();
    private final ArrayList<Buceador> buceadores = new ArrayList<>();

    private int ultimoId = 0;

    public boolean registrar(Animal animal) {
        if (animal == null) {
            return false;
        }
        if (animalesPorId.containsKey(animal.getId())) {
            return false;
        }
        animales.add(animal);
        animalesPorId.put(animal.getId(), animal);
        if (animal.getId() > ultimoId) {
            ultimoId = animal.getId();
        }
        clasificar(animal);
        return true;
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public List<Animal> buscarPorNombre(String nombre) {
        List<Animal> resultado = new ArrayList<>();
        if (nombre == null) {
            return resultado;
        }
        String buscado = nombre.trim().toLowerCase();
        for (Animal animal : animales) {
            if (animal.getNombre().toLowerCase().contains(buscado)) {
                resultado.add(animal);
            }
        }
        return resultado;
    }

    public boolean modificar(int id, String nombre, int edad, double peso, String habitat) {
        Animal animal = animalesPorId.get(id);
        if (animal == null) {
            return false;
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        if (edad < 0) {
            return false;
        }
        if (!Double.isFinite(peso) || peso <= 0) {
            return false;
        }
        if (habitat == null || habitat.trim().isEmpty()) {
            return false;
        }
        animal.setNombre(nombre);
        animal.setEdad(edad);
        animal.setPeso(peso);
        animal.setHabitat(habitat);
        return true;
    }

    public boolean eliminar(int id) {
        Animal animal = animalesPorId.remove(id);
        if (animal == null) {
            return false;
        }
        animales.removeIf(actual -> actual.getId() == id);
        desclasificar(animal);
        return true;
    }

    public List<Animal> listarAnimales() {
        return new ArrayList<>(animales);
    }

    public List<Animal> clasificarPorTipo(String tipo) {
        List<Animal> resultado = new ArrayList<>();
        if (tipo == null) {
            return resultado;
        }
        for (Animal animal : animales) {
            if (animal.obtenerTipoAnimal().equalsIgnoreCase(tipo.trim())) {
                resultado.add(animal);
            }
        }
        return resultado;
    }

    public List<Animal> clasificarPorCapacidad(String capacidad) {
        List<?> fuente;
        if (capacidad == null) {
            return new ArrayList<>();
        }
        switch (capacidad.trim().toLowerCase()) {
            case "volador" -> fuente = voladores;
            case "nadador" -> fuente = nadadores;
            case "caminante" -> fuente = caminantes;
            case "trepador" -> fuente = trepadores;
            case "corredor" -> fuente = corredores;
            case "buceador" -> fuente = buceadores;
            default -> {
                return new ArrayList<>();
            }
        }
        List<Animal> resultado = new ArrayList<>();
        for (Object elemento : fuente) {
            resultado.add((Animal) elemento);
        }
        return resultado;
    }

    public Animal duplicar(int id) {
        Animal original = animalesPorId.get(id);
        if (original == null) {
            return null;
        }
        Animal copia = original.copia();
        copia.setId(generarId());
        return registrar(copia) ? copia : null;
    }

    public List<Animal> animalesConVariasCapacidades() {
        List<Animal> resultado = new ArrayList<>();
        for (Animal animal : animales) {
            if (capacidadesDe(animal).size() >= 2) {
                resultado.add(animal);
            }
        }
        return resultado;
    }

    public Estadisticas calcularEstadisticas() {
        return new Estadisticas(new ArrayList<>(animales));
    }

    public List<Animal> getVoladores() {
        return comoAnimales(voladores);
    }

    public List<Animal> getNadadores() {
        return comoAnimales(nadadores);
    }

    public List<Animal> getCaminantes() {
        return comoAnimales(caminantes);
    }

    public List<Animal> getTrepadores() {
        return comoAnimales(trepadores);
    }

    public List<Animal> getCorredores() {
        return comoAnimales(corredores);
    }

    public List<Animal> getBuceadores() {
        return comoAnimales(buceadores);
    }

    public Map<String, List<Animal>> getColeccionesPorCapacidad() {
        Map<String, List<Animal>> mapa = new HashMap<>();
        mapa.put("Volador", getVoladores());
        mapa.put("Nadador", getNadadores());
        mapa.put("Caminante", getCaminantes());
        mapa.put("Trepador", getTrepadores());
        mapa.put("Corredor", getCorredores());
        mapa.put("Buceador", getBuceadores());
        return mapa;
    }

    public int totalAnimales() {
        return animales.size();
    }

    public int siguienteIdDisponible() {
        int candidato = Math.max(1, ultimoId + 1);
        while (animalesPorId.containsKey(candidato)) {
            candidato++;
        }
        return candidato;
    }

    public void limpiar() {
        animales.clear();
        animalesPorId.clear();
        voladores.clear();
        nadadores.clear();
        caminantes.clear();
        trepadores.clear();
        corredores.clear();
        buceadores.clear();
        ultimoId = 0;
    }

    public int totalPorCapacidad(String capacidad) {
        return clasificarPorCapacidad(capacidad).size();
    }

    public static List<String> capacidadesDe(Animal animal) {
        List<String> capacidades = new ArrayList<>();
        if (animal instanceof Volador) {
            capacidades.add("Volador");
        }
        if (animal instanceof Nadador) {
            capacidades.add("Nadador");
        }
        if (animal instanceof Caminante) {
            capacidades.add("Caminante");
        }
        if (animal instanceof Trepador) {
            capacidades.add("Trepador");
        }
        if (animal instanceof Corredor) {
            capacidades.add("Corredor");
        }
        if (animal instanceof Buceador) {
            capacidades.add("Buceador");
        }
        return capacidades;
    }

    private int generarId() {
        int candidato = Math.max(1, ultimoId + 1);
        while (animalesPorId.containsKey(candidato)) {
            candidato++;
        }
        ultimoId = candidato;
        return candidato;
    }

    private void clasificar(Animal animal) {
        if (animal instanceof Volador) {
            Volador volador = (Volador) animal;
            if (!voladores.contains(volador)) {
                voladores.add(volador);
            }
        }
        if (animal instanceof Nadador) {
            Nadador nadador = (Nadador) animal;
            if (!nadadores.contains(nadador)) {
                nadadores.add(nadador);
            }
        }
        if (animal instanceof Caminante) {
            Caminante caminante = (Caminante) animal;
            if (!caminantes.contains(caminante)) {
                caminantes.add(caminante);
            }
        }
        if (animal instanceof Trepador) {
            Trepador trepador = (Trepador) animal;
            if (!trepadores.contains(trepador)) {
                trepadores.add(trepador);
            }
        }
        if (animal instanceof Corredor) {
            Corredor corredor = (Corredor) animal;
            if (!corredores.contains(corredor)) {
                corredores.add(corredor);
            }
        }
        if (animal instanceof Buceador) {
            Buceador buceador = (Buceador) animal;
            if (!buceadores.contains(buceador)) {
                buceadores.add(buceador);
            }
        }
    }

    private void desclasificar(Animal animal) {
        if (animal instanceof Volador) {
            voladores.remove((Volador) animal);
        }
        if (animal instanceof Nadador) {
            nadadores.remove((Nadador) animal);
        }
        if (animal instanceof Caminante) {
            caminantes.remove((Caminante) animal);
        }
        if (animal instanceof Trepador) {
            trepadores.remove((Trepador) animal);
        }
        if (animal instanceof Corredor) {
            corredores.remove((Corredor) animal);
        }
        if (animal instanceof Buceador) {
            buceadores.remove((Buceador) animal);
        }
    }

    private static List<Animal> comoAnimales(List<?> lista) {
        List<Animal> resultado = new ArrayList<>();
        for (Object elemento : lista) {
            resultado.add((Animal) elemento);
        }
        return resultado;
    }
}
