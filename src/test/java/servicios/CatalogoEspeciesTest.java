package servicios;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import modelo.Animal;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CatalogoEspeciesTest {

    private Animal crear(String clase) {
        CatalogoEspecies.EspecieInfo info = CatalogoEspecies.buscar(clase);
        assertNotNull(info, "La especie debe existir en el catálogo: " + clase);
        return CatalogoEspecies.crear(clase, 1, "Animal", 2, 10.0, 100,
                "Hábitat", 0, info.valorExtraDefecto());
    }

    @Test
    void catalogoContieneLas27Especies() {
        assertEquals(27, CatalogoEspecies.listar().size());
    }

    @Test
    void catalogoCreaTodasLasEspeciesConSuTipoYCapacidades() {
        int id = 1;
        for (CatalogoEspecies.EspecieInfo info : CatalogoEspecies.listar()) {
            Animal animal = CatalogoEspecies.crear(info.clase(), id++, "Animal", 2, 10.0,
                    100, "Hábitat", 0, info.valorExtraDefecto());
            assertNotNull(animal);
            assertEquals(info.clase(), animal.getClass().getSimpleName());
            assertEquals(info.tipo(), animal.obtenerTipoAnimal());
            assertFalse(ParqueFauna.capacidadesDe(animal).isEmpty(), info.clase());
        }
        assertEquals(28, id);
    }

    @Test
    void laMatrizDeCapacidadesCoincideConLasInterfaces() {
        Animal elefante = crear("Elefante");
        assertFalse(elefante instanceof Volador);

        Animal pinguino = crear("Pinguino");
        assertFalse(pinguino instanceof Volador);
        assertTrue(pinguino instanceof Nadador);
        assertTrue(pinguino instanceof Buceador);
        assertTrue(pinguino instanceof Caminante);

        Animal jaguar = crear("Jaguar");
        assertTrue(jaguar instanceof Nadador);
        assertTrue(jaguar instanceof Caminante);
        assertTrue(jaguar instanceof Trepador);
        assertTrue(jaguar instanceof Corredor);
        assertFalse(jaguar instanceof Volador);
        assertFalse(jaguar instanceof Buceador);
        assertEquals(4, ParqueFauna.capacidadesDe(jaguar).size());

        Animal tiburon = crear("Tiburon");
        assertTrue(tiburon instanceof Nadador);
        assertTrue(tiburon instanceof Buceador);
        assertEquals(2, ParqueFauna.capacidadesDe(tiburon).size());

        Animal avestruz = crear("Avestruz");
        assertTrue(avestruz instanceof Caminante);
        assertTrue(avestruz instanceof Corredor);
        assertFalse(avestruz instanceof Volador);

        Animal pulpo = crear("Pulpo");
        assertTrue(pulpo instanceof Nadador);
        assertTrue(pulpo instanceof Buceador);
        assertEquals(2, ParqueFauna.capacidadesDe(pulpo).size());

        Animal pato = crear("Pato");
        assertTrue(pato instanceof Volador);
        assertTrue(pato instanceof Nadador);
        assertTrue(pato instanceof Caminante);
        assertEquals(3, ParqueFauna.capacidadesDe(pato).size());
    }

    @Test
    void catalogoAgrupaLosTiposEsperados() {
        long mamiferos = CatalogoEspecies.listar().stream()
                .filter(info -> info.tipo().equals("Mamífero")).count();
        long aves = CatalogoEspecies.listar().stream()
                .filter(info -> info.tipo().equals("Ave")).count();
        long reptiles = CatalogoEspecies.listar().stream()
                .filter(info -> info.tipo().equals("Reptil")).count();
        long peces = CatalogoEspecies.listar().stream()
                .filter(info -> info.tipo().equals("Pez")).count();
        long invertebrados = CatalogoEspecies.listar().stream()
                .filter(info -> info.tipo().equals("Invertebrado")).count();

        assertEquals(13, mamiferos);
        assertEquals(9, aves);
        assertEquals(3, reptiles);
        assertEquals(1, peces);
        assertEquals(1, invertebrados);
        assertEquals(27, mamiferos + aves + reptiles + peces + invertebrados);
    }

    @Test
    void buscarIgnoraMayusculasYDevuelveNullSiNoExiste() {
        assertNotNull(CatalogoEspecies.buscar("pato"));
        assertNotNull(CatalogoEspecies.buscar("TIBURON"));
        assertNull(CatalogoEspecies.buscar("Dragon"));
    }

    @Test
    void crearEspecieDesconocidaFallaConMensajeClaro() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> CatalogoEspecies.crear("Dragon", 1, "Fuego", 100, 50, 100,
                        "Cueva", 0, "Escamas"));
        assertTrue(error.getMessage().contains("Dragon"));
    }

    @Test
    void crearConExtraVacioFalla() {
        assertThrows(IllegalArgumentException.class,
                () -> CatalogoEspecies.crear("Delfin", 1, "Flipper", 5, 150, 100,
                        "Mar", 0, "   "));
    }

    @Test
    void listarNoEsModificable() {
        List<CatalogoEspecies.EspecieInfo> especies = CatalogoEspecies.listar();
        assertThrows(UnsupportedOperationException.class,
                () -> especies.add(new CatalogoEspecies.EspecieInfo(
                        "X", "X", "X", "X", CatalogoEspecies.TipoExtra.TEXTO, "X")));
    }
}
