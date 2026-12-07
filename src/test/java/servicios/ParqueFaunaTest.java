package servicios;

import contratos.Volador;
import modelo.Animal;
import modelo.Delfin;
import modelo.Elefante;
import modelo.Jaguar;
import modelo.Pato;
import modelo.Pulpo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParqueFaunaTest {

    private ParqueFauna parque;

    @BeforeEach
    void setUp() {
        parque = new ParqueFauna();
    }

    private Pato pato(int id, int energia) {
        return new Pato(id, "Pato" + id, 3, 1.2, energia, "Estanque", 0, 0.80);
    }

    private Elefante elefante(int id) {
        return new Elefante(id, "Elefante" + id, 12, 3000, 100, "Sabana", 0, "Escaso");
    }

    private Delfin delfin(int id, int energia) {
        return new Delfin(id, "Delfin" + id, 5, 150, energia, "Mar", 0, "Liso");
    }

    private Jaguar jaguar(int id) {
        return new Jaguar(id, "Jaguar" + id, 6, 95, 100, "Selva", 0, "Corto");
    }

    private Pulpo pulpo(int id) {
        return new Pulpo(id, "Pulpo" + id, 2, 12, 100, "Acuario", 0, "Quitinoso");
    }

    @Test
    void caso01RegistrarAnimalValido() {
        Pato pato = pato(1, 100);
        assertTrue(parque.registrar(pato));
        assertEquals(1, parque.totalAnimales());
        assertSame(pato, parque.buscarPorId(1));
    }

    @Test
    void caso02RechazarIdExistente() {
        assertTrue(parque.registrar(pato(1, 100)));
        assertFalse(parque.registrar(pato(1, 90)));
        assertEquals(1, parque.totalAnimales());
    }

    @Test
    void caso03RechazarEdadNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Pato", -1, 1.2, 100, "Estanque", 0, 0.8));
        assertEquals(0, parque.totalAnimales());
    }

    @Test
    void caso04RechazarPesoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Pato", 3, -0.5, 100, "Estanque", 0, 0.8));
        assertEquals(0, parque.totalAnimales());
    }

    @Test
    void caso05BuscarAnimalInexistente() {
        assertNull(parque.buscarPorId(99));
        assertTrue(parque.buscarPorNombre("fantasma").isEmpty());
    }

    @Test
    void caso06PatoVuelaConEnergia100() {
        Pato pato = pato(1, 100);
        pato.volar();
        assertEquals(85, pato.getEnergia());
    }

    @Test
    void caso07ElefanteNoPuedeVolar() {
        Elefante elefante = elefante(1);
        parque.registrar(elefante);
        assertFalse(elefante instanceof Volador);
        assertFalse(ParqueFauna.capacidadesDe(elefante).contains("Volador"));
        assertTrue(parque.clasificarPorCapacidad("Volador").isEmpty());
        assertTrue(parque.getCaminantes().contains(elefante));
    }

    @Test
    void caso08DelfinNadaConEnergia5YNoCambia() {
        Delfin delfin = delfin(1, 5);
        delfin.nadar();
        assertEquals(5, delfin.getEnergia());
    }

    @Test
    void caso09AlimentarSinParametrosConEnergia90() {
        Pato pato = pato(1, 90);
        pato.alimentar();
        assertEquals(100, pato.getEnergia());
        assertEquals(1, pato.getCantidadAlimentos());
    }

    @Test
    void caso10Descansar30MinutosConEnergia80() {
        Pato pato = pato(1, 80);
        pato.descansar(30);
        assertEquals(100, pato.getEnergia());
    }

    @Test
    void caso11DuplicarCreaObjetoIndependienteConNuevoId() {
        Pato original = pato(1, 85);
        parque.registrar(original);

        Animal copia = parque.duplicar(1);
        assertNotNull(copia);
        assertNotSame(original, copia);
        assertEquals(2, copia.getId());
        assertEquals(original.getNombre(), copia.getNombre());
        assertEquals(85, copia.getEnergia());
    }

    @Test
    void caso12ModificarLaCopiaNoCambiaElOriginal() {
        Pato original = pato(1, 85);
        parque.registrar(original);
        Animal copia = parque.duplicar(1);

        assertTrue(parque.modificar(copia.getId(), "Copia", 9, 2.5, "Otro hábitat"));
        assertEquals("Pato1", original.getNombre());
        assertEquals(3, original.getEdad());
        assertEquals(1.2, original.getPeso());
        assertEquals("Estanque", original.getHabitat());
        assertEquals("Copia", copia.getNombre());
    }

    @Test
    void caso13EliminarActualizaTodasLasColecciones() {
        Pato pato = pato(1, 100);
        Jaguar jaguar = jaguar(2);
        parque.registrar(pato);
        parque.registrar(jaguar);

        assertTrue(parque.eliminar(1));
        assertNull(parque.buscarPorId(1));
        assertEquals(1, parque.totalAnimales());
        assertFalse(parque.getVoladores().contains(pato));
        assertFalse(parque.getNadadores().contains(pato));
        assertFalse(parque.getCaminantes().contains(pato));
        assertTrue(parque.getNadadores().contains(jaguar));
        assertTrue(parque.getTrepadores().contains(jaguar));
    }

    @Test
    void caso14ClasificarVariasCapacidades() {
        Jaguar jaguar = jaguar(1);
        parque.registrar(jaguar);

        assertTrue(parque.getNadadores().contains(jaguar));
        assertTrue(parque.getCaminantes().contains(jaguar));
        assertTrue(parque.getTrepadores().contains(jaguar));
        assertTrue(parque.getCorredores().contains(jaguar));
        assertFalse(parque.getVoladores().contains(jaguar));
        assertFalse(parque.getBuceadores().contains(jaguar));
        assertEquals(4, ParqueFauna.capacidadesDe(jaguar).size());
    }

    @Test
    void caso15EstadisticasSinAnimalesNoFallan() {
        Estadisticas estadisticas = parque.calcularEstadisticas();
        assertEquals(0, estadisticas.getTotal());
        assertEquals(0, estadisticas.getPromedioEdad());
        assertEquals(0, estadisticas.getPromedioPeso());
        assertEquals(0, estadisticas.getPromedioEnergia());
        assertFalse(Double.isNaN(estadisticas.getPromedioEdad()));
        assertFalse(Double.isInfinite(estadisticas.getPromedioPeso()));
        assertTrue(estadisticas.getMayorPeso().isEmpty());
        assertTrue(estadisticas.getMayorEdad().isEmpty());
        assertTrue(estadisticas.resumen().contains("No hay animales"));
    }

    @Test
    void sincronizacionTrasRegistrarDuplicarYEliminar() {
        parque.registrar(pato(1, 100));
        parque.duplicar(1);
        assertEquals(2, parque.totalAnimales());
        assertEquals(2, parque.getVoladores().size());
        assertEquals(2, parque.getNadadores().size());
        assertEquals(2, parque.getCaminantes().size());

        parque.eliminar(1);
        assertEquals(1, parque.totalAnimales());
        assertEquals(1, parque.getVoladores().size());
        assertEquals(1, parque.getNadadores().size());
        assertEquals(1, parque.getCaminantes().size());
    }

    @Test
    void estadisticasConDatosCalculanPromediosYExtremos() {
        Pato pato = pato(1, 10);
        pato.setCantidadAlimentos(2);
        Elefante elefante = elefante(2);
        Delfin delfin = delfin(3, 80);
        parque.registrar(pato);
        parque.registrar(elefante);
        parque.registrar(delfin);

        Estadisticas estadisticas = parque.calcularEstadisticas();
        assertEquals(3, estadisticas.getTotal());
        assertEquals(2, estadisticas.getTotalAlimentaciones());
        assertTrue(estadisticas.getMayorPeso().contains(elefante));
        assertTrue(estadisticas.getMayorEdad().contains(elefante));
        assertTrue(estadisticas.getEnergiaBaja().contains(pato));
        assertFalse(estadisticas.getEnergiaBaja().contains(delfin));
        assertEquals(3, estadisticas.getUnaCapacidad() + estadisticas.getDosCapacidades()
                + estadisticas.getTresOMasCapacidades());
    }

    @Test
    void modificarValidaDatosYNoDejaEstadoParcial() {
        parque.registrar(pato(1, 100));
        assertFalse(parque.modificar(1, "", 4, 2.0, "Otro"));
        assertFalse(parque.modificar(1, "Nombre", -1, 2.0, "Otro"));
        assertFalse(parque.modificar(1, "Nombre", 4, 0, "Otro"));
        assertFalse(parque.modificar(1, "Nombre", 4, 2.0, ""));
        assertEquals("Pato1", parque.buscarPorId(1).getNombre());
        assertEquals(3, parque.buscarPorId(1).getEdad());
    }

    @Test
    void buscarPorNombreEsParcialYSinDistinguirMayusculas() {
        parque.registrar(new Pato(1, "Lucas", 3, 1.2, 100, "Estanque", 0, 0.8));
        parque.registrar(new Pato(2, "Lucía", 4, 1.3, 100, "Estanque", 0, 0.8));
        List<Animal> encontrados = parque.buscarPorNombre("luc");
        assertEquals(2, encontrados.size());
    }

    @Test
    void listarAnimalesDevuelveCopiaDefensiva() {
        parque.registrar(pato(1, 100));
        List<Animal> lista = parque.listarAnimales();
        lista.clear();
        assertEquals(1, parque.totalAnimales());
    }

    @Test
    void duplicarDistintasClasesConservaTipoYAsignaIdNuevo() {
        parque.registrar(pato(1, 100));
        parque.registrar(jaguar(2));
        parque.registrar(pulpo(3));

        Animal copiaPato = parque.duplicar(1);
        Animal copiaJaguar = parque.duplicar(2);
        Animal copiaPulpo = parque.duplicar(3);

        assertTrue(copiaPato instanceof Pato);
        assertTrue(copiaJaguar instanceof Jaguar);
        assertTrue(copiaPulpo instanceof Pulpo);
        assertEquals(4, copiaPato.getId());
        assertEquals(5, copiaJaguar.getId());
        assertEquals(6, copiaPulpo.getId());
    }

    @Test
    void siguienteIdYLimpiarFuncionan() {
        assertEquals(1, parque.siguienteIdDisponible());
        parque.registrar(pato(10, 100));
        assertEquals(11, parque.siguienteIdDisponible());
        parque.limpiar();
        assertEquals(0, parque.totalAnimales());
        assertEquals(1, parque.siguienteIdDisponible());
    }
}
