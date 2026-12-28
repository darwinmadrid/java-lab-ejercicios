# Clase 7 · Bucle for

## Tablas con filtro · 5/5

Genera las tablas de multiplicar de un intervalo en orden descendente. Dentro de cada tabla conserva solo los productos divisibles por un divisor dado.

### Entrada

Cuatro enteros, inicio, fin, límite y divisor. Exige 1 ≤ inicio ≤ fin ≤ 12, límite de 1 a 20 y divisor de 1 a 10. Si falla algo, imprime INVALIDO y termina. Usa Scanner. Puedes suponer que los tokens tienen el tipo indicado.

### Salida y reglas

Para cada tabla desde fin hasta inicio, multiplica por 1 hasta límite inclusive. Imprime una línea con número de tabla, cantidad aceptada y suma aceptada. Incluye las tablas vacías. Acaba con TOTAL seguido del número y la suma de todos los productos aceptados. Separa campos con un espacio. No añadas mensajes de consola.

### Requisitos

Usa dos for anidados, uno descendente y otro ascendente. Reinicia los acumuladores parciales en el bloque adecuado y conserva los globales. Sin arrays. Añade un comentario que justifique por qué conoces de antemano el número de iteraciones.

### Evaluación sobre 10

- Índices, dirección y límites inclusivos · 4 pt.
- Filtro y acumuladores por tabla y globales · 3 pt.
- Validación y filas vacías · 2 pt.
- Justificación del for · 1 pt.

### Casos de prueba

Entrada `2 3 4 2`

Salida esperada

```text
3 2 18
2 4 20
TOTAL 6 38
```

Entrada `7 7 3 7`

Salida esperada

```text
7 3 42
TOTAL 3 42
```

Entrada `1 1 2 5`

Salida esperada

```text
1 0 0
TOTAL 0 0
```

Entrada `4 2 3 1`

Salida esperada

```text
INVALIDO
```

Entrada `1 2 3 0`

Salida esperada

```text
INVALIDO
```

Este README sustituye al comentario inicial de la plantilla.

## Entrega

Completa `Reto07.java` respetando el nombre de la clase pública. En la terminal, dentro de esta carpeta:

```bash
javac Reto07.java
java Reto07
```

Prueba varias entradas y revisa la salida. Guarda, haz commit y push; después solicita la corrección desde Java Lab. Para ejercicios adicionales, añade archivos con nombres de clase únicos.
