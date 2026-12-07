package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnimalTest {

    private Pato pato(int energia) {
        return new Pato(1, "Lucas", 3, 1.2, energia, "Estanque", 0, 0.80);
    }

    @Test
    void alimentarSinParametrosSumaVeinteYCuentaUnaVez() {
        Pato pato = pato(90);
        pato.alimentar();
        assertEquals(100, pato.getEnergia());
        assertEquals(1, pato.getCantidadAlimentos());
    }

    @Test
    void alimentarConCantidadSumaCincoPorUnidadYCuentaUnaVez() {
        Pato pato = pato(50);
        pato.alimentar(3);
        assertEquals(65, pato.getEnergia());
        assertEquals(1, pato.getCantidadAlimentos());
    }

    @Test
    void descansarSinParametrosSumaDiez() {
        Pato pato = pato(30);
        pato.descansar();
        assertEquals(40, pato.getEnergia());
    }

    @Test
    void descansarConMinutosSumaUnoPorMinutoYLimitaA100() {
        Pato pato = pato(80);
        pato.descansar(30);
        assertEquals(100, pato.getEnergia());
    }

    @Test
    void energiaNuncaSuperaCienNiBajaDeCero() {
        Pato pato = pato(100);
        pato.alimentar(50);
        assertEquals(100, pato.getEnergia());

        Pato agotado = pato(0);
        agotado.volar();
        assertEquals(0, agotado.getEnergia());
        agotado.descansar();
        assertEquals(10, agotado.getEnergia());
    }

    @Test
    void validaIdEdadPesoEnergiaNombreYHabitat() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(0, "Lucas", 3, 1.2, 100, "Estanque", 0, 0.8));
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Lucas", -1, 1.2, 100, "Estanque", 0, 0.8));
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Lucas", 3, 0, 100, "Estanque", 0, 0.8));
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Lucas", 3, 1.2, 101, "Estanque", 0, 0.8));
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "   ", 3, 1.2, 100, "Estanque", 0, 0.8));
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Lucas", 3, 1.2, 100, "  ", 0, 0.8));
        assertThrows(IllegalArgumentException.class,
                () -> new Pato(1, "Lucas", 3, 1.2, 100, "Estanque", -1, 0.8));
    }

    @Test
    void rechazaCantidadesYMinutosNoPositivos() {
        Pato pato = pato(50);
        assertThrows(IllegalArgumentException.class, () -> pato.alimentar(0));
        assertThrows(IllegalArgumentException.class, () -> pato.alimentar(-2));
        assertThrows(IllegalArgumentException.class, () -> pato.descansar(0));
        assertThrows(IllegalArgumentException.class, () -> pato.descansar(-5));
        assertEquals(50, pato.getEnergia());
        assertEquals(0, pato.getCantidadAlimentos());
    }

    @Test
    void cadaCapacidadConsumeSuCosto() {
        Aguila aguila = new Aguila(1, "Rayo", 2, 4, 100, "Cielo", 0, 1.8);
        aguila.volar();
        assertEquals(85, aguila.getEnergia());

        Delfin delfin = new Delfin(2, "Flipper", 5, 150, 100, "Mar", 0, "Liso");
        delfin.nadar();
        assertEquals(90, delfin.getEnergia());

        Perro perro = new Perro(3, "Toby", 4, 12, 100, "Casa", 0, "Corto");
        perro.caminar();
        assertEquals(95, perro.getEnergia());

        Mono mono = new Mono(4, "Kiko", 6, 8, 100, "Selva", 0, "Largo");
        mono.trepar();
        assertEquals(88, mono.getEnergia());

        Guepardo guepardo = new Guepardo(5, "Veloz", 5, 55, 100, "Sabana", 0, "Manchado");
        guepardo.correr();
        assertEquals(80, guepardo.getEnergia());

        Pulpo pulpo = new Pulpo(6, "Octavio", 2, 12, 100, "Acuario", 0, "Quitinoso");
        pulpo.bucear();
        assertEquals(82, pulpo.getEnergia());
    }

    @Test
    void actividadSinEnergiaNoModificaElValor() {
        Delfin delfin = new Delfin(1, "Flipper", 5, 150, 5, "Mar", 0, "Liso");
        delfin.nadar();
        assertEquals(5, delfin.getEnergia());
        assertFalse(delfin.tieneEnergia(Animal.COSTO_NADAR));
    }

    @Test
    void copiaCovarianteEsIndependiente() {
        Pato original = new Pato(1, "Lucas", 3, 1.2, 100, "Estanque", 2, 0.80);
        Pato copia = original.copia();

        assertNotSame(original, copia);
        assertEquals(original.getId(), copia.getId());
        assertEquals(original.getEnvergaduraAlas(), copia.getEnvergaduraAlas());

        copia.setNombre("Otro");
        copia.setEnergia(50);
        copia.setEnvergaduraAlas(2.0);

        assertEquals("Lucas", original.getNombre());
        assertEquals(100, original.getEnergia());
        assertEquals(0.80, original.getEnvergaduraAlas());
    }

    @Test
    void polimorfismoEInstanceofFuncionan() {
        Animal animal = new Delfin(1, "Flipper", 5, 150, 100, "Mar", 0, "Liso");
        assertTrue(animal instanceof Nadador);
        assertTrue(animal instanceof Animal);
        assertFalse(animal instanceof Volador);
        assertEquals("Mamífero", animal.obtenerTipoAnimal());

        Caminante caminante = new Perro(2, "Toby", 4, 12, 100, "Casa", 0, "Corto");
        assertTrue(caminante instanceof Corredor);
        assertTrue(caminante instanceof Animal);
    }

    @Test
    void trepadorYCorredorSonInterfacesIndependientes() {
        Mono mono = new Mono(1, "Kiko", 6, 8, 100, "Selva", 0, "Largo");
        assertTrue(mono instanceof Trepador);
        assertFalse(mono instanceof Corredor);

        Guepardo guepardo = new Guepardo(2, "Veloz", 5, 55, 100, "Sabana", 0, "Manchado");
        assertTrue(guepardo instanceof Corredor);
        assertFalse(guepardo instanceof Trepador);
    }
}
