# Cambios sobre SeedScout (https://github.com/CJH3139/SeedScout, Apache 2.0)

- Clic izquierdo en una estructura abre una tarjeta con nombre, coordenadas y opciones (antes ponía waypoint y cerraba el mapa).
- "Marcar como completada", guardado por semilla y dimensión en config/seedscout.json.
- Palomita verde en el mapa y "(completada)" en los resultados.
- Traducción al español (es_mx, es_es).

Sin compilar ni probar en el juego.

## Compilar (requiere JDK 25)
Windows: gradlew.bat :26.3:fabric:build
Linux/macOS: ./gradlew :26.3:fabric:build

El .jar queda en versions/26.3/fabric/build/libs (usa el que no termina en -sources).
Copialo a la carpeta mods, quita el SeedScout original y deja Fabric API.
