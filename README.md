# Sistema de gestión de un parque de fauna

Proyecto Java de Programación Orientada a Objetos para administrar un parque de fauna. Permite registrar, consultar, clasificar, alimentar, hacer descansar, ejecutar actividades, duplicar, eliminar y obtener estadísticas de **27 especies** de animales.

El repositorio incluye dos formas de uso sobre el mismo modelo y servicio:

- **Consola interactiva** con `Scanner` (`app.Main`), tal como exige la tarea.
- **Interfaz gráfica JavaFX** (`app.Launcher`), añadida como valor agregado sin sustituir la consola.

> El archivo `Deber_Parque_Fauna.pdf` no estaba presente en el repositorio. Los requisitos se tomaron de `AGENTS.md`. La matriz de capacidades original de clase tampoco estaba incluida; por eso la matriz de este proyecto es una **propuesta de implementación coherente**, documentada en `documentacion/matriz_capacidades.csv` y en la sección de decisiones.

---

## 1. Requisitos

- **JDK 17 o superior**. El proyecto se compiló y probó con **JDK 27** (`C:\Program Files\Java\jdk-27`).
- **Maven 3.9+**. Se usó el Maven incluido en IntelliJ IDEA 2026.2.3:
  `C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.3\plugins\maven-plugin\lib\maven3\bin\mvn.cmd`
- **JavaFX 21.0.13** y **JUnit 5.11.4**, descargados automáticamente por Maven. No requiere instalación manual.
- No usa base de datos, servidor ni dependencias externas distintas de JavaFX y JUnit.

---

## 2. Estructura de paquetes

```text
PARK/
├── AGENTS.md
├── README.md
├── pom.xml
├── .gitignore
├── documentacion/
│   ├── matriz_capacidades.csv
│   └── pruebas.md
├── diagramas/
│   ├── UML.puml
│   └── UML.png
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── app/
    │   │   │   ├── Main.java              # Entrada de consola
    │   │   │   ├── Launcher.java          # Entrada JavaFX
    │   │   │   ├── AppJavaFx.java         # Aplicación y pestañas
    │   │   │   ├── consola/
    │   │   │   │   ├── MenuConsola.java
    │   │   │   │   └── EntradaConsola.java
    │   │   │   └── ui/
    │   │   │       ├── PanelParque.java
    │   │   │       ├── PanelRegistro.java
    │   │   │       ├── PanelAnimales.java
    │   │   │       ├── PanelActividades.java
    │   │   │       ├── PanelEstadisticas.java
    │   │   │       ├── PanelCapacidades.java
    │   │   │       └── UtilUi.java
    │   │   ├── contratos/
    │   │   │   ├── Volador.java
    │   │   │   ├── Nadador.java
    │   │   │   ├── Caminante.java
    │   │   │   ├── Trepador.java
    │   │   │   ├── Corredor.java
    │   │   │   └── Buceador.java
    │   │   ├── modelo/
    │   │   │   ├── Animal.java
    │   │   │   ├── Mamifero.java
    │   │   │   ├── Ave.java
    │   │   │   ├── Reptil.java
    │   │   │   ├── Pez.java
    │   │   │   ├── Invertebrado.java
    │   │   │   └── [27 clases concretas]
    │   │   └── servicios/
    │   │       ├── ParqueFauna.java
    │   │       ├── Estadisticas.java
    │   │       └── CatalogoEspecies.java
    │   └── resources/
    │       └── app/
    │           └── estilos.css
    └── test/
        └── java/
            ├── app/consola/ConsolaTest.java
            ├── modelo/AnimalTest.java
            └── servicios/
                ├── ParqueFaunaTest.java
                └── CatalogoEspeciesTest.java
```

---

## 3. Compilación y ejecución

### 3.1 Desde IntelliJ IDEA

1. Abrir la carpeta `PARK` o el archivo `pom.xml` como proyecto Maven.
2. Esperar la importación de dependencias.
3. Para la **consola**: ejecutar la clase `app.Main`.
4. Para la **interfaz JavaFX**: ejecutar la clase `app.Launcher`.
5. Para las **pruebas**: clic derecho en `src/test/java` → *Run All Tests*.

### 3.2 Desde PowerShell

Definir la ruta de Maven una vez:

```powershell
$mvn = 'C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.3\plugins\maven-plugin\lib\maven3\bin\mvn.cmd'
```

Compilar:

```powershell
& $mvn -B clean compile
```

Ejecutar pruebas:

```powershell
& $mvn -B test
```

Ejecutar la consola:

```powershell
& $mvn -B exec:java
```

o directamente con Java:

```powershell
java -cp target/classes app.Main
```

Ejecutar la interfaz JavaFX:

```powershell
& $mvn -B javafx:run
```

### 3.3 Codificación de la consola

En IntelliJ la consola usa UTF-8 y los acentos se ven correctamente. En una terminal de Windows con otra página de códigos puede verse `�`; para corregirlo:

```powershell
chcp 65001
```

---

## 4. Uso del menú de consola

Al iniciar se muestra:

```text
1. Registrar animal
2. Mostrar todos los animales
3. Buscar animal por ID
4. Buscar animal por nombre
5. Modificar información de un animal
6. Eliminar animal
7. Escuchar sonidos
8. Clasificar animales por tipo
9. Clasificar animales por capacidad
10. Ejecutar actividad de un animal
11. Alimentar animal
12. Permitir descansar a un animal
13. Duplicar animal
14. Mostrar animales con varias capacidades
15. Mostrar estadísticas
0. Salir
```

Ejemplo de registro:

```text
Seleccione una opción: 1
--- ESPECIES DISPONIBLES ---
 1. Pato                 (Ave)
 ...
Seleccione una opción: 1
ID (entero positivo): 1
Nombre: Lucas
Edad (años): 3
Peso (kg): 1.2
Energía inicial (0-100): 100
Hábitat: Estanque
Cantidad de alimentos: 0
Envergadura de alas (m) [0.80]: 0.8
Registro exitoso: #1 Lucas (Pato)
```

Ejemplo de actividad:

```text
Seleccione una opción: 10
--- CAPACIDADES ---
1. Volador
...
Seleccione una opción: 1
ID del animal: 1
Energía anterior: 100
Lucas vuela. Energía: 100 -> 85.
Energía posterior: 85
```

Si se intenta una capacidad no soportada, por ejemplo que un elefante vuele, el sistema informa que la capacidad no corresponde. Si la energía es insuficiente, no se ejecuta la actividad y la energía no cambia.

---

## 5. Especies y capacidades

Tipos: **Mamífero** (13), **Ave** (9), **Reptil** (3), **Pez** (1), **Invertebrado** (1). Total: **27**.

| # | Especie | Tipo | Capacidades |
|---|---------|------|-------------|
| 1 | Pato | Ave | Volador, Nadador, Caminante |
| 2 | Águila | Ave | Volador |
| 3 | Pingüino | Ave | Nadador, Caminante, Buceador |
| 4 | Tortuga terrestre | Reptil | Caminante |
| 5 | Delfín | Mamífero | Nadador, Buceador |
| 6 | Ganso | Ave | Volador, Nadador, Caminante |
| 7 | Cisne | Ave | Volador, Nadador, Caminante |
| 8 | Foca | Mamífero | Nadador, Caminante, Buceador |
| 9 | Elefante | Mamífero | Caminante, Corredor |
| 10 | Murciélago | Mamífero | Volador |
| 11 | Avestruz | Ave | Caminante, Corredor |
| 12 | Tiburón | Pez | Nadador, Buceador |
| 13 | Cocodrilo | Reptil | Nadador, Caminante, Buceador |
| 14 | Hipopótamo | Mamífero | Nadador, Caminante, Buceador |
| 15 | Flamenco | Ave | Volador, Caminante |
| 16 | Perro | Mamífero | Caminante, Corredor |
| 17 | Orca | Mamífero | Nadador, Buceador |
| 18 | Pelícano | Ave | Volador, Nadador, Caminante |
| 19 | Mono | Mamífero | Caminante, Trepador |
| 20 | Jaguar | Mamífero | Nadador, Caminante, Trepador, Corredor |
| 21 | Guepardo | Mamífero | Caminante, Corredor |
| 22 | Koala | Mamífero | Caminante, Trepador |
| 23 | Nutria | Mamífero | Nadador, Caminante, Buceador |
| 24 | Pulpo | Invertebrado | Nadador, Buceador |
| 25 | Caballo | Mamífero | Caminante, Corredor |
| 26 | Tucán | Ave | Volador, Trepador |
| 27 | Serpiente | Reptil | Caminante, Trepador |

Las especies de libre elección fueron **Caballo**, **Tucán** y **Serpiente**. La matriz completa está en `documentacion/matriz_capacidades.csv` y coincide con las interfaces que implementa cada clase.

---

## 6. Reglas de energía y alimentación

| Acción | Cambio de energía |
|--------|-------------------|
| Alimentar sin parámetros | +20 |
| Alimentar con cantidad | +5 por unidad |
| Descansar sin parámetros | +10 |
| Descansar con minutos | +1 por minuto |
| Volar | -15 |
| Nadar | -10 |
| Caminar | -5 |
| Trepar | -12 |
| Correr | -20 |
| Bucear | -18 |

Reglas implementadas:

- La energía siempre queda en el intervalo **[0, 100]**.
- Una actividad no se ejecuta si la energía es menor que su costo; se informa el motivo y no se modifica la energía.
- `alimentar()` y `alimentar(cantidad)` incrementan `cantidadAlimentos` **exactamente en 1** por llamada válida.
- `alimentar(cantidad)` rechaza cantidades no positivas; el incremento es `5 * cantidad`.
- `descansar(minutos)` rechaza minutos no positivos; el incremento es `1 * minutos`.
- No se usan métodos vacíos para capacidades que una especie no posee.

---

## 7. Decisiones de diseño

1. **Consola y JavaFX comparten el mismo modelo y servicio.** `ParqueFauna` no depende de la interfaz; ambos clientes usan `CatalogoEspecies` para crear animales.
2. **Matriz de capacidades propuesta.** No estaba en el repositorio ni en el PDF entregado. Se eligieron capacidades habituales por especie y se documentan como propuesta, no como matriz del docente. El elefante no vuela.
3. **Especies de libre elección:** Caballo, Tucán y Serpiente, compatibles con las jerarquías existentes.
4. **Clases abstractas intermedias:** `Mamifero` (`tipoPelaje`), `Ave` (`envergaduraAlas`), `Reptil` (`temperaturaCorporal`), `Pez` (`tipoAgua`) e `Invertebrado` (`tipoExoesqueleto`).
5. **Retorno covariante:** cada clase concreta sobrescribe `copia()` con su propio tipo. `ParqueFauna.duplicar` asigna un ID nuevo antes de registrar.
6. **Clasificación automática:** al registrar, `ParqueFauna` usa `instanceof` y casting explícito seguro para agregar el animal a las listas de capacidades. Al eliminar, lo retira de todas.
7. **Colecciones encapsuladas:** las listas internas son privadas; los getters devuelven copias para evitar modificaciones externas.
8. **Estadísticas inmutables:** `Estadisticas` calcula todo en su constructor y expone solo getters; con parque vacío devuelve promedios 0 y mensajes informativos, sin `NaN` ni división para cero. Si hay empate en el mayor peso o en la mayor edad, se muestran **todos los animales empatados**.
9. **JavaFX opcional:** se agregó una interfaz con pestañas de animales, registro, actividades, estadísticas y capacidades, además de datos de demostración. No reemplaza el menú de consola exigido.

---

## 8. Pruebas

Se ejecutaron **46 pruebas JUnit 5** con el comando `mvn test`:

```text
Tests run: 46, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Incluyen los **16 casos obligatorios** y pruebas adicionales de límites de energía, validaciones, costos de las seis capacidades, copia independiente, sincronización de colecciones, catálogo de 27 especies y manejo de opciones inválidas. El detalle real está en `documentacion/pruebas.md`.

---

## 9. Respuestas a las preguntas de la tarea

### 1. ¿Qué ventajas proporciona la herencia multinivel?

Permite reutilizar atributos y métodos comunes en varios niveles, especializar comportamiento sin duplicar código y tratar todos los objetos como `Animal` mediante polimorfismo. Por ejemplo, `Animal → Ave → Pato` comparte lo común de un animal y de un ave, y añade lo propio del pato. Facilita el mantenimiento: un cambio en `Animal` beneficia a todas las especies.

### 2. ¿Por qué las capacidades son interfaces?

Porque una capacidad es un **contrato de comportamiento**, no una identidad taxonómica. Un jaguar puede nadar, caminar, trepar y correr, pero no deja de ser mamífero. Java permite implementar varias interfaces, así que un animal puede tener varias capacidades sin herencia múltiple de clases. Además, evita métodos vacíos: cada especie implementa solo lo que realmente hace.

### 3. ¿Qué diferencia existe entre `extends` e `implements`?

`extends` se usa para heredar de una clase (una sola en Java) y hereda estado y comportamiento. `implements` se usa para comprometerse con un contrato de interfaz (varias a la vez) y obliga a implementar sus métodos. Una clase puede `extends` una clase abstracta e `implements` varias interfaces.

### 4. ¿Por qué un animal puede pertenecer a varias colecciones?

Porque las colecciones de capacidades son **vistas** del mismo objeto según las interfaces que implementa. Un jaguar es `Nadador`, `Caminante`, `Trepador` y `Corredor`, por lo que aparece en esas cuatro listas, pero sigue siendo un solo objeto en `animales`. Esto permite clasificar sin duplicar instancias.

### 5. ¿Qué ventaja proporciona el retorno covariante?

Permite que una clase concreta declare `public Pato copia()` en lugar de `public Animal copia()`. El llamador obtiene el tipo específico sin casting, se conserva la seguridad de tipos y se conserva el tipo concreto de la copia. Sigue siendo compatible con el contrato `Animal copia()` de la clase base.

### 6. ¿Por qué usar `instanceof` antes de un casting?

Porque un casting a una interfaz o clase no compatible lanza `ClassCastException`. `instanceof` verifica que el objeto realmente implemente esa capacidad antes de convertirlo, lo que hace la clasificación segura. Es la base de la clasificación automática en `ParqueFauna`.

### 7. ¿Qué ventajas ofrece `HashMap` frente a `ArrayList` al buscar por ID?

`HashMap` ofrece búsqueda promedio **O(1)** por clave, mientras que una búsqueda lineal en `ArrayList` es **O(n)**. Además, la clave entera garantiza unicidad de ID de forma natural. `ArrayList` se conserva para el orden de registro y para recorrer todos los animales.

### 8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?

Crear una clase concreta que extienda la clase abstracta correcta e implemente las interfaces de sus capacidades, sobrescribiendo `emitirSonido()`, `obtenerTipoAnimal()`, `copia()` y las actividades. Luego agregarla a `CatalogoEspecies`. `ParqueFauna` la clasificará automáticamente con `instanceof`, sin tocar las clases existentes. Esto sigue el principio abierto/cerrado.

---

## 10. Diagramas

El archivo fuente PlantUML está en `diagramas/UML.puml` y la imagen generada en `diagramas/UML.png`. Incluye `Animal`, las clases abstractas intermedias, las 27 especies, las seis interfaces, `ParqueFauna` y sus colecciones.

Para regenerar la imagen:

```powershell
java -jar plantuml.jar -tpng diagramas/UML.puml
```

---

## 11. Entregables

- Código fuente completo en `src/main/java`.
- 27 clases concretas de animales.
- Seis interfaces de capacidad.
- Clases abstractas `Animal`, `Mamifero`, `Ave`, `Reptil`, `Pez` e `Invertebrado`.
- `ArrayList` y `HashMap` en `ParqueFauna`.
- Menú de consola con `Scanner` y validaciones.
- Interfaz JavaFX opcional.
- `documentacion/matriz_capacidades.csv`.
- `documentacion/pruebas.md` con 46 pruebas reales.
- `diagramas/UML.puml` y `diagramas/UML.png`.
- Proyecto que compila y ejecuta con Maven.
