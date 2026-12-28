# Clase 8 · Código limpio y modular

## Presupuesto de pintura · 5/5

Calcula cuánta pintura comprar para dos paredes rectangulares, descontando una puerta de la primera pared.

### Entrada

Seis enteros en metros, ancho y alto de la primera pared, de la segunda y de la puerta, por ese orden. Cada dimensión debe estar entre 1 y 50. La puerta debe caber por ancho y por alto en la primera pared, sin girarla. Ante un error imprime INVALIDO y termina. Usa Scanner. Puedes suponer que los tokens tienen el tipo indicado.

### Salida y reglas

Aplica dos manos a la superficie neta. Un bote cubre 8 m² de una mano y cuesta 15 €. Compra solo botes completos, redondeando hacia arriba una sola vez sobre el total. Imprime superficie neta antes de las manos, botes y coste en euros como enteros separados por espacios. No añadas mensajes de consola.

### Requisitos

Usa constantes con nombre para manos, cobertura y precio. Reutiliza un método de área para los tres rectángulos. Separa validación, cálculo de botes y coste en métodos con parámetros y retorno, sin leer ni imprimir dentro de ellos. main coordina la entrada y salida. Documenta una prueba aislada de cada método en comentarios.

### Evaluación sobre 10

- Responsabilidades y reutilización · 4 pt.
- Área neta, redondeo y coste · 3 pt.
- Validación dimensional y pruebas aisladas · 2 pt.
- Nombres y constantes · 1 pt.

### Casos de prueba

Entrada `3 3 2 2 1 1`

Salida esperada

```text
12 3 45
```

Entrada `3 3 2 2 1 2`

Salida esperada

```text
11 3 45
```

Entrada `2 2 1 1 2 2`

Salida esperada

```text
1 1 15
```

Entrada `2 5 2 2 3 1`

Salida esperada

```text
INVALIDO
```

Entrada `0 3 2 2 1 1`

Salida esperada

```text
INVALIDO
```

Este README sustituye al comentario inicial de la plantilla.

## Entrega

Completa `Reto08.java` respetando el nombre de la clase pública. En la terminal, dentro de esta carpeta:

```bash
javac Reto08.java
java Reto08
```

Prueba varias entradas y revisa la salida. Guarda, haz commit y push; después solicita la corrección desde Java Lab. Para ejercicios adicionales, añade archivos con nombres de clase únicos.
