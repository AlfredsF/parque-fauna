# Especificación maestra para OpenCode --- Sistema de gestión de un parque de fauna

> **Objetivo:** implementar y completar el proyecto Java de Programación
> Orientada a Objetos descrito en el PDF `Deber_Parque_Fauna.pdf`. Este
> documento convierte los requisitos de la tarea en instrucciones
> verificables para OpenCode.
>
> **Regla principal:** antes de modificar archivos, inspecciona todo el
> proyecto existente. Utiliza el proyecto de clase como punto de partida
> y conserva su estructura, nombres, contratos y matriz de capacidades
> cuando ya existan. No reemplaces trabajo previo sin necesidad.

------------------------------------------------------------------------

## 1. Rol y forma de trabajo

Actúa como desarrollador Java senior y revisor técnico especializado en
POO.

1.  Analiza el repositorio completo antes de escribir código.
2.  Identifica el JDK configurado, sistema de construcción (si existe),
    paquetes, clases, interfaces, convenciones y código ya implementado.
3.  Reutiliza y completa lo que exista. No crees clases duplicadas ni
    cambies nombres públicos sin una razón técnica.
4.  Trabaja por fases pequeñas. Después de cada fase, compila y corrige
    los errores antes de continuar.
5.  No declares una fase terminada si no está implementada y verificada.
6.  No uses bibliotecas externas, interfaz gráfica ni base de datos. La
    tarea solicita Java de consola con `Scanner`.
7.  No inventes requisitos que contradigan el PDF. Cuando falte
    información ---especialmente la matriz de capacidades original de
    clase--- inspecciona el repositorio. Si tampoco está allí, crea una
    propuesta coherente, documenta que es una decisión de implementación
    y no la presentes como una matriz entregada por el docente.
8.  Mantén el código legible, modular, comentado solo donde aporte
    claridad y adecuado para un estudiante que debe explicar y
    defenderlo.
9.  No uses métodos vacíos para capacidades que una especie no posee.
10. Al finalizar, entrega un resumen de archivos creados/modificados,
    decisiones tomadas, comandos de compilación/ejecución y resultados
    reales de pruebas.

## 2. Objetivo académico y conceptos obligatorios

El sistema debe demostrar:

-   Clases y objetos.
-   Encapsulamiento.
-   Constructores y sobrecarga de constructores cuando sea útil.
-   Getters y setters con validaciones.
-   Sobrecarga y sobrescritura de métodos.
-   Herencia simple y herencia multinivel.
-   Clases abstractas.
-   Retorno covariante.
-   Interfaces múltiples.
-   Polimorfismo.
-   `instanceof` y casting explícito seguro.
-   `ArrayList` y `HashMap`.
-   Paquetes.
-   Menú interactivo por consola.
-   Pruebas de funcionamiento y documentación.

El sistema administra animales de un parque: registrar, consultar,
clasificar, alimentar, descansar, ejecutar actividades, duplicar,
eliminar y generar estadísticas.

## 3. Estructura y organización esperada

Respeta la estructura existente si ya está organizada. Si el repositorio
no tiene estructura, utiliza como base:

``` text
ParqueFauna/
├── README.md
├── diagramas/
│   └── UML.png
├── documentacion/
│   ├── matriz_capacidades.csv
│   └── pruebas.md
└── src/
    ├── app/
    │   └── Main.java
    ├── contratos/
    │   ├── Volador.java
    │   ├── Nadador.java
    │   ├── Caminante.java
    │   ├── Trepador.java
    │   ├── Corredor.java
    │   └── Buceador.java
    ├── modelo/
    │   ├── Animal.java
    │   ├── Mamifero.java
    │   ├── Ave.java
    │   ├── Reptil.java
    │   ├── Pez.java
    │   ├── Invertebrado.java
    │   └── [clases concretas de animales]
    └── servicios/
        └── ParqueFauna.java
```

No crees `module-info.java`, Maven o Gradle si el proyecto actual no los
necesita. Si ya existen, respétalos.

## 4. Modelo base: `Animal`

Crear o completar `Animal` como clase abstracta.

### 4.1 Atributos privados obligatorios

  Atributo              Tipo       Regla de validación
  --------------------- ---------- -----------------------------------------------
  `id`                  `int`      Positivo y único dentro del parque
  `nombre`              `String`   No nulo ni vacío; eliminar espacios sobrantes
  `edad`                `int`      No negativa
  `peso`                `double`   Mayor que cero y valor numérico válido
  `energia`             `int`      Entre 0 y 100
  `habitat`             `String`   Hábitat asignado; no nulo ni vacío
  `cantidadAlimentos`   `int`      No negativa

Todos los atributos deben ser `private`. Proporciona constructores,
getters y setters con validación. Evita que un setter permita dejar el
objeto en un estado inválido. Para `id`, la unicidad se verifica en
`ParqueFauna`, porque depende del conjunto de animales registrados.

### 4.2 Métodos requeridos

``` java
public abstract void emitirSonido();
public abstract String obtenerTipoAnimal();
public abstract Animal copia();

public void mostrarInformacion();
public void descansar();
public void descansar(int minutos);
public void alimentar();
public void alimentar(int cantidad);
```

Los métodos concretos deben tener implementación real. Se permite
agregar métodos auxiliares privados/protegidos si mejoran el diseño.

### 4.3 Reglas de energía y alimentación

La energía siempre debe permanecer en el intervalo `[0, 100]`.

  Acción                       Cambio de energía
  -------------------------- -------------------
  Alimentar sin parámetros                   +20
  Alimentar con cantidad           +5 por unidad
  Descansar sin parámetros                   +10
  Descansar con minutos            +1 por minuto
  Volar                                      -15
  Nadar                                      -10
  Caminar                                     -5
  Trepar                                     -12
  Correr                                     -20
  Bucear                                     -18

Reglas: - Limitar la energía a un máximo de 100 y mínimo de 0. - No
ejecutar una actividad si el animal no tiene energía suficiente para
pagar su costo. - Si no hay energía suficiente, informar el motivo y no
cambiar energía. - Validar minutos y cantidad para que no sean negativos
ni inválidos. - Cada llamada válida a `alimentar()` o
`alimentar(cantidad)` incrementa `cantidadAlimentos` exactamente en uno,
no en la cantidad de unidades. - Una alimentación válida aplica su
incremento y limita el resultado a 100. - No confundir los valores de
simulación con datos biológicos.

**Criterio para `alimentar(int cantidad)`:** el incremento es
`5 * cantidad`. Rechaza cantidades no positivas, salvo que el código de
clase existente o una instrucción explícita del docente establezca otra
regla; documenta la decisión.

## 5. Herencia multinivel

Crear las siguientes clases abstractas intermedias, cada una con al
menos un atributo propio, privado, con constructor y métodos de acceso
validados:

  -----------------------------------------------------------------------
  Clase abstracta         Animales que pertenecen Atributo sugerido
                          a ella                  
  ----------------------- ----------------------- -----------------------
  `Mamifero`              Delfín, Foca, Elefante, `tipoPelaje`
                          Murciélago, Hipopótamo, 
                          Perro, Orca             

  `Ave`                   Pato, Águila, Pingüino, `envergaduraAlas`
                          Ganso, Cisne, Avestruz, 
                          Flamenco, Pelícano      

  `Reptil`                Tortuga terrestre,      `temperaturaCorporal`
                          Cocodrilo               

  `Pez`                   Tiburón                 `tipoAgua`

  `Invertebrado`          Pulpo                   atributo propio elegido
                                                  y documentado
  -----------------------------------------------------------------------

Requisitos: - Usar `extends` y `super(...)` correctamente. - Encapsular
los atributos. - Implementar constructores que inicialicen toda la
cadena de herencia. - Sobrescribir métodos cuando corresponda. - Las
clases intermedias deben ser abstractas. - `Invertebrado` es obligatorio
para ubicar al Pulpo. - No fuerces a una especie a pertenecer a una
jerarquía incorrecta.

## 6. Interfaces de capacidades

Deben existir exactamente estas seis interfaces funcionales, salvo que
el proyecto de clase ya tenga contratos equivalentes que deban
conservarse:

``` java
public interface Volador { void volar(); }
public interface Nadador { void nadar(); }
public interface Caminante { void caminar(); }
public interface Trepador { void trepar(); }
public interface Corredor { void correr(); }
public interface Buceador { void bucear(); }
```

Cada método debe ejecutar la actividad correspondiente, consumir la
energía indicada y rechazarla si la energía es insuficiente. Las clases
implementan únicamente las interfaces de capacidades habituales de su
especie. No agregues métodos vacíos para simular capacidades
inexistentes.

## 7. Especies obligatorias: mínimo 27 clases concretas

Deben existir como mínimo las siguientes 27 clases concretas:

### 7.1 Lista inicial

1.  `Pato`
2.  `Aguila` (o `Águila`, respetando las convenciones y nombres ya
    existentes)
3.  `Pinguino`
4.  `TortugaTerrestre`
5.  `Delfin`
6.  `Ganso`
7.  `Cisne`
8.  `Foca`
9.  `Elefante`
10. `Murcielago`
11. `Avestruz`
12. `Tiburon`
13. `Cocodrilo`
14. `Hipopotamo`
15. `Flamenco`
16. `Perro`
17. `Orca`
18. `Pelicano`
19. Una especie de libre elección
20. Una segunda especie de libre elección
21. Una tercera especie de libre elección

### 7.2 Especies adicionales exigidas

22. `Mono`
23. `Jaguar`
24. `Guepardo`
25. `Koala`
26. `Nutria`
27. `Pulpo`

Si el proyecto ya contiene especies adicionales, no las elimines. El
total mínimo exigido es 27 clases concretas de animales.

**Importante sobre las tres especies de libre elección:** revisa primero
el proyecto de clase para descubrir si ya fueron elegidas. Si no
aparecen, selecciona tres especies compatibles con las jerarquías y
capacidades del sistema, y deja constancia de cuáles elegiste en el
README y en la matriz CSV.

## 8. Matriz de capacidades

La tarea indica que se debe conservar la matriz de capacidades elaborada
en clase e implementar solo las capacidades habituales de cada especie.
La matriz original no está incluida en el PDF entregado.

Procedimiento obligatorio: 1. Busca en el repositorio archivos,
comentarios o documentación con la matriz de capacidades previa. 2. Si
la encuentras, consérvala y complétala para las seis interfaces. 3. Si
no existe, prepara una matriz propuesta y coherente para las 27
especies. Señala claramente en `README.md` que es una propuesta de
implementación porque el documento de la tarea no proporciona la matriz
original. 4. No asignes capacidades a todos los animales
indiscriminadamente. 5. Verifica que las capacidades asignadas sean
compatibles con el diseño y que el ejemplo del enunciado se cumpla: el
Elefante no puede volar. 6. Genera
`documentacion/matriz_capacidades.csv` con columnas como:

``` csv
animal,Volador,Nadador,Caminante,Trepador,Corredor,Buceador
```

Usa `SI`/`NO` o `true`/`false` de forma consistente. La matriz debe
corresponder exactamente a las interfaces implementadas por cada clase.

## 9. Servicio `ParqueFauna`

Crear o completar una clase que administre todas las instancias.

### 9.1 Colecciones obligatorias

``` java
ArrayList<Animal> animales = new ArrayList<>();
HashMap<Integer, Animal> animalesPorId = new HashMap<>();

ArrayList<Volador> voladores = new ArrayList<>();
ArrayList<Nadador> nadadores = new ArrayList<>();
ArrayList<Caminante> caminantes = new ArrayList<>();
ArrayList<Trepador> trepadores = new ArrayList<>();
ArrayList<Corredor> corredores = new ArrayList<>();
ArrayList<Buceador> buceadores = new ArrayList<>();
```

Las colecciones pueden ser `private final`, con acceso controlado
mediante métodos.

### 9.2 Operaciones y consistencia

Implementar: - Registrar animal. - Buscar por ID. - Buscar por nombre. -
Modificar información. - Eliminar animal. - Clasificar por tipo. -
Clasificar por capacidad. - Duplicar animal. - Listar animales con
varias capacidades. - Obtener estadísticas.

Reglas críticas: - No permitir IDs repetidos. - Al registrar, clasificar
automáticamente con `instanceof` y casting explícito seguro. - Al
eliminar, retirar el animal de `animales`, `animalesPorId` y de todas
las listas de capacidades que correspondan. - Al duplicar, actualizar
todas las colecciones. - Evitar registros duplicados en las listas de
capacidades. - Mantener las colecciones sincronizadas en toda
operación. - No exponer las listas internas para que otro componente las
modifique sin control. - Para buscar por ID, usar el `HashMap` como
mecanismo principal.

### 9.3 Retorno covariante y copia independiente

En `Animal`:

``` java
public abstract Animal copia();
```

Cada clase concreta debe sobrescribirlo con retorno covariante. Ejemplo:

``` java
@Override
public Pato copia() {
    // Construir y retornar una nueva instancia Pato
}
```

Reglas: - La copia conserva el tipo concreto y todos los atributos
pertinentes, incluidos los heredados. - La copia es un objeto
independiente: modificarla no modifica el original. - Antes de
registrarla debe recibir un ID nuevo y único. - No registrar la copia
con el mismo ID del original. - Evitar compartir referencias mutables
entre original y copia. - Si la clase concreta tiene atributos
adicionales, copiarlos también.

## 10. Menú interactivo obligatorio

Implementar con `Scanner`. Debe permanecer activo hasta que el usuario
seleccione `0`.

``` text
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

### 10.1 Registro

-   Permitir seleccionar el tipo de animal entre las 27 especies.
-   Solicitar los datos necesarios por teclado.
-   Validar cada dato antes de construir o registrar el animal.
-   Rechazar ID duplicado.
-   Manejar entradas no numéricas sin cerrar el programa.
-   Mostrar confirmación o motivo concreto de rechazo.

### 10.2 Submenú de capacidades

Mostrar las listas de: - Voladores. - Nadadores. - Caminantes. -
Trepadores. - Corredores. - Buceadores. - Opción `0` para regresar.

### 10.3 Submenú de actividades

Permitir: - Volar. - Nadar. - Caminar. - Trepar. - Correr. - Bucear. -
Opción `0` para regresar.

Antes de ejecutar una actividad: 1. Solicitar el ID. 2. Verificar que el
animal exista. 3. Verificar que implemente la interfaz correspondiente.
4. Verificar energía suficiente. 5. Ejecutar la actividad y mostrar
energía anterior y posterior, o el motivo por el que se rechazó.

Ejemplo obligatorio: rechazar que un Elefante vuele porque no soporta
esa capacidad.

## 11. Estadísticas obligatorias

Las estadísticas deben calcularse con los datos actuales del parque, no
con valores fijos.

Mostrar: 1. Total de animales registrados. 2. Cantidad de animales por
tipo/especie. 3. Cantidad de animales por cada capacidad. 4. Animales
con exactamente una capacidad. 5. Animales con exactamente dos
capacidades. 6. Animales con tres o más capacidades. 7. Promedio de
edad. 8. Promedio de peso. 9. Promedio de energía. 10. Animal de mayor
peso. 11. Animal de mayor edad. 12. Animales con energía inferior a 20.
13. Total de alimentaciones (suma de `cantidadAlimentos`).

Reglas: - Si no hay animales, mostrar un mensaje informativo y no
dividir para cero. - Si hay empate en mayor peso o edad, definir y
documentar si se muestran todos los empatados o uno. - Mostrar promedios
con formato decimal legible. - No producir `NaN`, `Infinity` ni
excepciones cuando las colecciones estén vacías.

## 12. Pruebas de funcionamiento: 16 casos obligatorios

Crear `documentacion/pruebas.md` con una tabla de 16 casos, resultado
esperado, resultado obtenido y estado. Ejecutar pruebas reales; no
marcar como aprobado un caso que no se haya probado.

  ------------------------------------------------------------------------
                            Nº Caso                  Resultado esperado
  ---------------------------- --------------------- ---------------------
                             1 Registrar animal      Registro exitoso
                               válido                

                             2 Registrar un ID       Operación rechazada
                               existente             

                             3 Registrar edad        Operación rechazada
                               negativa              

                             4 Registrar peso        Operación rechazada
                               negativo              

                             5 Buscar animal         Mensaje informativo
                               inexistente           

                             6 Pato vuela con        Energía final 85
                               energía 100           

                             7 Elefante intenta      Capacidad no
                               volar                 soportada

                             8 Delfín nada con       Energía insuficiente;
                               energía 5             energía sin cambios

                             9 Alimentar sin         Energía final 100 y
                               parámetros con        contador +1
                               energía 90            

                            10 Descansar 30 minutos  Energía final 100
                               con energía 80        

                            11 Duplicar animal       Se crea un objeto
                                                     independiente con
                                                     nuevo ID

                            12 Modificar la copia    El original no cambia

                            13 Eliminar animal       Todas las colecciones
                                                     quedan actualizadas

                            14 Clasificar varias     Aparece en todas y
                               capacidades           solo en las listas
                                                     que corresponden

                            15 Estadísticas sin      Se muestran sin
                               animales              errores ni división
                                                     para cero

                            16 Seleccionar opción    Mensaje y retorno al
                               inválida              menú
  ------------------------------------------------------------------------

Añade pruebas adicionales para: - Límites de energía 0 y 100. -
Cantidad/minutos inválidos. - IDs no positivos. - Nombre/hábitat
vacío. - Cada una de las seis capacidades y sus consumos. - Duplicación
de distintas clases concretas. - Sincronización de listas después de
registrar, duplicar y eliminar.

## 13. Documentación y UML

### README.md

Incluir: - Nombre: **Sistema de gestión de un parque de fauna**. -
Descripción y objetivo. - Requisitos del JDK detectado. - Estructura de
paquetes. - Instrucciones exactas de compilación y ejecución para el
entorno del repositorio. - Ejemplos de uso del menú. - Lista de especies
y capacidades. - Decisiones de diseño, especialmente la matriz de
capacidades si tuvo que proponerse. - Resumen de pruebas. - Respuestas
claras a las ocho preguntas:

1.  ¿Qué ventajas proporciona la herencia multinivel?
2.  ¿Por qué las capacidades son interfaces?
3.  ¿Qué diferencia existe entre `extends` e `implements`?
4.  ¿Por qué un animal puede pertenecer a varias colecciones?
5.  ¿Qué ventaja proporciona el retorno covariante?
6.  ¿Por qué usar `instanceof` antes de un casting?
7.  ¿Qué ventajas ofrece `HashMap` frente a `ArrayList` al buscar por
    ID?
8.  ¿Cómo incorporar una nueva especie sin modificar las clases
    existentes?

### UML

Crear o actualizar `diagramas/UML.png` con: - `Animal` y sus
atributos/métodos principales. - Clases abstractas intermedias. - Las
clases concretas. - Las seis interfaces. - Relaciones `extends` e
`implements`. - `ParqueFauna` y sus relaciones/colecciones.

Si no hay una herramienta de diagramación instalada, genera primero un
archivo fuente de diagrama (por ejemplo PlantUML o Mermaid) y explica
cómo exportarlo. No afirmes que existe un PNG si no se generó realmente.

## 14. Criterios de evaluación: priorización

La rúbrica suma 10 puntos. Prioriza según estos pesos:

  Criterio                                          Puntos
  ----------------------------------------------- --------
  Encapsulamiento, constructores y validaciones          1
  Clases abstractas y herencia multinivel                1
  Múltiples interfaces                                 1.5
  Sobrecarga y sobrescritura                             1
  Retorno covariante y copia independiente               1
  Polimorfismo, casting e `instanceof`                   1
  `ArrayList` y `HashMap`                                1
  Menú y reglas de negocio                             1.5
  Paquetes, UML y documentación                        0.5
  Pruebas                                              0.5
  **Total**                                         **10**

No sacrifiques las funcionalidades de mayor puntaje. Sin embargo, todos
los entregables y requisitos obligatorios deben completarse.

## 15. Entregables finales obligatorios

El proyecto debe quedar listo para publicar en GitHub con: - Código
fuente completo. - Mínimo 27 clases concretas de animales. - Seis
interfaces. - Clases abstractas intermedias y `Invertebrado`. - UML. -
Matriz de capacidades actualizada en CSV. - README. - Tabla documentada
de 16 pruebas con resultados. - Proyecto que compile y se ejecute
correctamente.

No se requiere GUI, base de datos ni dependencias externas.

## 16. Plan de ejecución para OpenCode

Sigue este orden y no avances si la fase actual no compila:

### Fase A --- Auditoría

-   Inspeccionar árbol de archivos.
-   Leer todas las clases e interfaces.
-   Detectar JDK y configuración.
-   Identificar matriz de capacidades y clases ya existentes.
-   Presentar un diagnóstico breve y un plan sin modificar aún el
    código.

### Fase B --- Modelo y contratos

-   Completar `Animal`.
-   Completar interfaces.
-   Crear/ajustar clases abstractas intermedias.
-   Verificar constructores, validaciones, encapsulamiento y
    compilación.

### Fase C --- Especies

-   Completar las 27 clases concretas.
-   Asignar capacidades según la matriz disponible.
-   Implementar sonidos, tipo, actividades y copia covariante.
-   Verificar que no existan métodos vacíos para capacidades no
    soportadas.

### Fase D --- Administración

-   Implementar `ParqueFauna`.
-   Mantener sincronizadas todas las colecciones.
-   Implementar registro, búsqueda, modificación, eliminación,
    clasificación y duplicación.
-   Probar la unicidad de ID y la independencia de copias.

### Fase E --- Interfaz de consola

-   Implementar el menú y submenús con `Scanner`.
-   Validar entradas.
-   Evitar que una entrada incorrecta termine el programa.
-   Implementar estadísticas completas.

### Fase F --- Verificación

-   Compilar el proyecto completo.
-   Ejecutar los 16 casos obligatorios y pruebas adicionales.
-   Corregir todos los defectos detectados.
-   No ocultar errores ni simular resultados de pruebas.

### Fase G --- Documentación

-   Crear/actualizar README.
-   Generar CSV de capacidades.
-   Documentar pruebas reales.
-   Generar UML y comprobar que los archivos existan.

### Fase H --- Revisión final

-   Buscar atributos no privados.
-   Buscar métodos vacíos o `TODO` pendientes.
-   Verificar el total de clases concretas.
-   Verificar las seis interfaces.
-   Verificar consistencia de las colecciones.
-   Compilar desde cero y ejecutar el menú.
-   Presentar un informe final de cumplimiento.

## 17. Condiciones de aceptación (checklist)

-   [ ] El proyecto existente fue inspeccionado y reutilizado.
-   [ ] Todos los atributos de `Animal` y clases intermedias están
    encapsulados.
-   [ ] Validaciones implementadas.
-   [ ] Energía limitada a 0--100.
-   [ ] Costos de las seis actividades correctos.
-   [ ] Alimentación incrementa el contador una vez por llamada válida.
-   [ ] Herencia multinivel implementada.
-   [ ] Seis interfaces implementadas.
-   [ ] Al menos 27 clases concretas.
-   [ ] Matriz de capacidades coincide con el código.
-   [ ] `ArrayList` y `HashMap` implementados.
-   [ ] Clasificación segura con `instanceof` y casting.
-   [ ] Colecciones sincronizadas al registrar, duplicar y eliminar.
-   [ ] Copia independiente con nuevo ID y retorno covariante.
-   [ ] Menú completo con `Scanner`.
-   [ ] Estadísticas completas y seguras con parque vacío.
-   [ ] 16 casos de prueba documentados con resultados reales.
-   [ ] README con las ocho respuestas.
-   [ ] UML y CSV generados.
-   [ ] Compilación y ejecución verificadas.

**Instrucción final:** comienza por la Fase A. Primero inspecciona el
repositorio y presenta el diagnóstico. Después implementa las fases en
orden, conservando el trabajo existente. No te limites a explicar qué
habría que hacer: realiza los cambios en los archivos del proyecto y
verifica cada etapa.
