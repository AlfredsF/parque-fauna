# Pruebas de funcionamiento

Proyecto: **Sistema de gestión de un parque de fauna**
Fecha de ejecución: **2026-12-07**
Comando ejecutado:

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.3\plugins\maven-plugin\lib\maven3\bin\mvn.cmd' -B test
```

Resultado global real:

```text
Tests run: 46, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## 1. Casos obligatorios (16)

| Nº | Caso | Resultado esperado | Resultado obtenido | Estado |
|----|------|--------------------|--------------------|--------|
| 1 | Registrar animal válido | Registro exitoso | `caso01RegistrarAnimalValido`: el parque contiene 1 animal y `buscarPorId(1)` devuelve la misma instancia | APROBADO |
| 2 | Registrar un ID existente | Operación rechazada | `caso02RechazarIdExistente`: el segundo registro devuelve `false` y el total sigue en 1 | APROBADO |
| 3 | Registrar edad negativa | Operación rechazada | `caso03RechazarEdadNegativa`: el constructor lanza `IllegalArgumentException` | APROBADO |
| 4 | Registrar peso negativo | Operación rechazada | `caso04RechazarPesoNegativo`: el constructor lanza `IllegalArgumentException` | APROBADO |
| 5 | Buscar animal inexistente | Mensaje informativo | `caso05BuscarAnimalInexistente`: `buscarPorId(99)` devuelve `null` y la búsqueda por nombre devuelve lista vacía | APROBADO |
| 6 | Pato vuela con energía 100 | Energía final 85 | `caso06PatoVuelaConEnergia100`: energía final 85 | APROBADO |
| 7 | Elefante intenta volar | Capacidad no soportada | `caso07ElefanteNoPuedeVolar`: no es `Volador`, no aparece en la lista de voladores y sí aparece en caminantes | APROBADO |
| 8 | Delfín nada con energía 5 | Energía insuficiente; energía sin cambios | `caso08DelfinNadaConEnergia5YNoCambia`: energía final 5 | APROBADO |
| 9 | Alimentar sin parámetros con energía 90 | Energía final 100 y contador +1 | `caso09AlimentarSinParametrosConEnergia90`: energía 100, `cantidadAlimentos` 1 | APROBADO |
| 10 | Descansar 30 minutos con energía 80 | Energía final 100 | `caso10Descansar30MinutosConEnergia80`: energía final 100 | APROBADO |
| 11 | Duplicar animal | Objeto independiente con nuevo ID | `caso11DuplicarCreaObjetoIndependienteConNuevoId`: copia con ID 2, distinta instancia, mismos datos | APROBADO |
| 12 | Modificar la copia | El original no cambia | `caso12ModificarLaCopiaNoCambiaElOriginal`: el original conserva nombre, edad, peso y hábitat | APROBADO |
| 13 | Eliminar animal | Todas las colecciones actualizadas | `caso13EliminarActualizaTodasLasColecciones`: desaparece de `animales`, `animalesPorId`, voladores, nadadores y caminantes | APROBADO |
| 14 | Clasificar varias capacidades | Aparece en todas y solo en las listas que corresponden | `caso14ClasificarVariasCapacidades`: el jaguar aparece en nadadores, caminantes, trepadores y corredores; no en voladores ni buceadores | APROBADO |
| 15 | Estadísticas sin animales | Sin errores ni división para cero | `caso15EstadisticasSinAnimalesNoFallan`: total 0, promedios 0, sin `NaN`/`Infinity`, resumen informativo | APROBADO |
| 16 | Seleccionar opción inválida | Mensaje y retorno al menú | `ConsolaTest.menuInformaOpcionInvalidaYVuelveAlMenuSinCerrarse`: imprime «Opción inválida», vuelve al menú y termina con 0 sin excepción | APROBADO |

## 2. Pruebas adicionales

| Caso | Clase / método | Resultado obtenido | Estado |
|------|----------------|--------------------|--------|
| Alimentar con cantidad | `AnimalTest.alimentarConCantidadSumaCincoPorUnidadYCuentaUnaVez` | 50 + 5×3 = 65 y contador +1 | APROBADO |
| Descansar con minutos | `AnimalTest.descansarConMinutosSumaUnoPorMinutoYLimitaA100` | 80 + 30 = 100 | APROBADO |
| Límites de energía 0 y 100 | `AnimalTest.energiaNuncaSuperaCienNiBajaDeCero` | No supera 100; una actividad sin energía no cambia el valor; descansar recupera 10 | APROBADO |
| Validación de ID, edad, peso, energía, nombre y hábitat | `AnimalTest.validaIdEdadPesoEnergiaNombreYHabitat` | Todos los casos inválidos lanzan `IllegalArgumentException` | APROBADO |
| Cantidad/minutos no positivos | `AnimalTest.rechazaCantidadesYMinutosNoPositivos` | `alimentar(0)`, `alimentar(-2)`, `descansar(0)` y `descansar(-5)` son rechazados sin modificar el estado | APROBADO |
| Costos de las seis capacidades | `AnimalTest.cadaCapacidadConsumeSuCosto` | Volar 15, nadar 10, caminar 5, trepar 12, correr 20, bucear 18 | APROBADO |
| Actividad sin energía suficiente | `AnimalTest.actividadSinEnergiaNoModificaElValor` | Delfín con energía 5 conserva 5 | APROBADO |
| Copia covariante independiente | `AnimalTest.copiaCovarianteEsIndependiente` | La copia conserva el tipo y sus atributos; modificarla no altera el original | APROBADO |
| Polimorfismo e `instanceof` | `AnimalTest.polimorfismoEInstanceofFuncionan` | Un delfín es `Animal` y `Nadador`, no `Volador` | APROBADO |
| Interfaces independientes | `AnimalTest.trepadorYCorredorSonInterfacesIndependientes` | El mono es trepador y no corredor; el guepardo es corredor y no trepador | APROBADO |
| Sincronización tras registrar, duplicar y eliminar | `ParqueFaunaTest.sincronizacionTrasRegistrarDuplicarYEliminar` | Las listas generales y por capacidad quedan con 2, luego con 1 | APROBADO |
| Estadísticas con datos | `ParqueFaunaTest.estadisticasConDatosCalculanPromediosYExtremos` | Totales, promedios, mayor peso, mayor edad, energía baja y alimentaciones correctos | APROBADO |
| Modificación con datos inválidos | `ParqueFaunaTest.modificarValidaDatosYNoDejaEstadoParcial` | Los datos inválidos se rechazan y el animal conserva sus valores | APROBADO |
| Búsqueda parcial por nombre | `ParqueFaunaTest.buscarPorNombreEsParcialYSinDistinguirMayusculas` | «luc» encuentra «Lucas» y «Lucía» | APROBADO |
| Copia defensiva de listas | `ParqueFaunaTest.listarAnimalesDevuelveCopiaDefensiva` | Vaciar la lista devuelta no afecta al parque | APROBADO |
| Duplicar distintas clases | `ParqueFaunaTest.duplicarDistintasClasesConservaTipoYAsignaIdNuevo` | Pato, jaguar y pulpo conservan su clase y reciben IDs 4, 5 y 6 | APROBADO |
| Siguiente ID y limpiar | `ParqueFaunaTest.siguienteIdYLimpiarFuncionan` | IDs consecutivos y reinicio correcto | APROBADO |
| Catálogo de 27 especies | `CatalogoEspeciesTest.catalogoContieneLas27Especies` | 27 especies registradas | APROBADO |
| Creación de todas las especies | `CatalogoEspeciesTest.catalogoCreaTodasLasEspeciesConSuTipoYCapacidades` | Las 27 se construyen con su tipo y al menos una capacidad | APROBADO |
| Matriz de capacidades | `CatalogoEspeciesTest.laMatrizDeCapacidadesCoincideConLasInterfaces` | Elefante no vuela; jaguar tiene 4 capacidades; tiburón 2; pulpo 2; pato 3 | APROBADO |
| Agrupación por tipo | `CatalogoEspeciesTest.catalogoAgrupaLosTiposEsperados` | 13 mamíferos, 9 aves, 3 reptiles, 1 pez, 1 invertebrado | APROBADO |
| Búsqueda en catálogo | `CatalogoEspeciesTest.buscarIgnoraMayusculasYDevuelveNullSiNoExiste` | «pato» y «TIBURON» encontrados; «Dragon» devuelve `null` | APROBADO |
| Especie desconocida | `CatalogoEspeciesTest.crearEspecieDesconocidaFallaConMensajeClaro` | Lanza `IllegalArgumentException` con el nombre de la especie | APROBADO |
| Extra vacío | `CatalogoEspeciesTest.crearConExtraVacioFalla` | Lanza `IllegalArgumentException` | APROBADO |
| Catálogo inmutable | `CatalogoEspeciesTest.listarNoEsModificable` | `UnsupportedOperationException` al intentar agregar | APROBADO |
| Parseo de opciones | `ConsolaTest.parseOpcionAceptaRangoYRechazaInvalidos` | 0 y 15 válidos; 16, -1, «abc» y vacío devuelven -1 | APROBADO |
| Parseo numérico | `ConsolaTest.parseEnteroYParseDoubleAceptanFormatosValidos` | Acepta espacios, coma y punto decimal | APROBADO |
| Salida con 0 | `ConsolaTest.menuTerminaConCeroSinErrores` | El menú termina sin excepciones | APROBADO |

## 3. Observaciones

- Las pruebas se ejecutaron con JUnit 5 y Maven Surefire 3.5.2 sobre JDK 27 con `release 17`.
- No se modificó manualmente ningún resultado: el estado APROBADO corresponde a la ejecución real anterior.
- La consola muestra acentos correctamente en IntelliJ o en una terminal configurada con UTF-8 (`chcp 65001`). En terminales con otra página de códigos pueden verse caracteres de reemplazo, sin afectar la lógica.
