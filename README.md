
# Proyecto Intérprete

Este repositorio contiene un intérprete sencillo para un robot que ejecuta instrucciones en español.

Objetivo

- Proveer un intérprete en Java que lea instrucciones y las ejecute sobre un modelo de robot virtual.
- Servir como ejemplo didáctico de análisis, interpretación y pruebas de instrucciones.

Modelo de instrucciones

El proyecto ya incluye una implementación basada en árbol de expresiones en `src/main/java/com/interpreter`.

Comandos implementados

- `AVANZAR <n>` — avanzar N pasos (ej.: `AVANZAR 3`).
- `GIRAR <IZQUIERDA|DERECHA>` — girar a la izquierda o derecha (ej.: `GIRAR IZQUIERDA`).
- `REPETIR <n> [ ... ]` — repetir un bloque de instrucciones (ej.: `REPETIR 2 [ AVANZAR 1; GIRAR DERECHA ]`).

Ejecución rápida

```bash
mvn -v
mvn package
# Ejecutar la clase de ejemplo que construye y ejecuta el árbol de instrucciones
java -cp target/classes com.interpreter.Main
```

Si empaqueta el proyecto como JAR, puede ejecutarlo con:

```bash
mvn package
java -cp target/interpreter-0.1.0-SNAPSHOT.jar com.interpreter.Main
```

Cómo ejecutar en un IDE

- IntelliJ IDEA: `File → Open...` y seleccione la carpeta del proyecto. Maven será detectado; ejecute la clase `com.interpreter.Main`.
- Eclipse: `File → Import → Existing Maven Projects` y seleccione la carpeta; luego `Run As → Java Application` en `com.interpreter.Main`.
- VS Code: Instale el Java Extension Pack. Abra la carpeta y use la vista Run o las configuraciones en `.vscode/`.

Siguientes pasos sugeridos

Notas

- El proyecto usa Java 17 por defecto. Cambie `maven.compiler.source` y `maven.compiler.target` en `pom.xml` si necesita otra versión.

