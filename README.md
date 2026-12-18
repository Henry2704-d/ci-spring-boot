# Integrantes
- Gregory Jiménez
- Steven Brazales
- Lucas Karlsson
- Henry Olmedo
- Guillermo Vaca
- David Jacome

# Integración continua con Spring Boot

[![CI Spring Boot](https://github.com/Henry2704-d/ci-spring-boot/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Henry2704-d/ci-spring-boot/actions/workflows/ci.yml)

**ISWZ2202 · Diseño y Arquitectura de Software**  
Ingeniería de Software · Facultad de Ingeniería y Ciencias Aplicadas

La API calcula los puntos de un equipo en la fase de grupos de un torneo. Cada victoria suma tres puntos, cada empate suma uno y cada derrota cuenta como partido jugado sin sumar puntos.

## Cómo verificar la integración continua

Con cada `push` a `main`, [GitHub Actions](https://github.com/Henry2704-d/ci-spring-boot/actions/workflows/ci.yml) ejecuta el [flujo de CI](.github/workflows/ci.yml) en Ubuntu con Java 17. Al abrir una ejecución y seleccionar **build** se puede revisar cada paso.

| Etapa | Qué se comprueba |
| --- | --- |
| Compilación | Maven compila el código con Java 17 y genera el ejecutable `target/torneo.jar`. |
| 9 pruebas unitarias | [ResultadosTest](src/test/java/ec/edu/udla/torneo/ResultadosTest.java) verifica el puntaje, los resultados negativos y las sumas que exceden el rango de un entero de 32 bits. |
| 4 pruebas de integración | [TablaControllerIT](src/test/java/ec/edu/udla/torneo/TablaControllerIT.java) levanta el servidor en un puerto aleatorio y comprueba la respuesta JSON y los errores HTTP 400. |
| Imagen Docker | Docker empaqueta el JAR, inicia el contenedor y comprueba que dos victorias, un empate y una derrota producen cuatro partidos y siete puntos. |

El comando `mvn clean verify` ejecuta las pruebas unitarias con Surefire y las de integración con Failsafe. Si falla alguna prueba o falta uno de los conjuntos, el flujo se detiene antes de construir la imagen.

## Ejecución local

Con JDK 17, Maven y Docker instalados, ejecutar desde la raíz del repositorio en una terminal.

```sh
mvn clean verify
docker build -t myapp:latest .
docker run --rm -p 8080:8080 myapp:latest
```

Abrir [la consulta de ejemplo](http://localhost:8080/api/puntos?victorias=2&empates=1&derrotas=1) en el navegador o probar desde otra terminal.

```sh
curl "http://localhost:8080/api/puntos?victorias=2&empates=1&derrotas=1"
```

La respuesta esperada es la siguiente.

```json
{"partidos":4,"puntos":7}
```

## Usar la imagen de GitHub Actions

En una ejecución exitosa, descargar el archivo de **Artifacts** cuyo nombre comienza con `myapp-` y extraer el ZIP. La imagen queda disponible durante siete días. Desde la carpeta que contiene `myapp.tar.gz`, ejecutar estos comandos.

```sh
docker load -i myapp.tar.gz
docker run --rm -p 8080:8080 myapp:latest
```
