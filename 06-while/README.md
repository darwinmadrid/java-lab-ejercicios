# Clase 6 · Bucles while

## Cierre de caja · 5/5

Procesa importes en céntimos hasta el cierre. Cuenta ventas válidas y rechazadas, y calcula la mayor racha de ventas válidas consecutivas.

### Entrada

Una secuencia de enteros con al menos un −1. El primer −1 cierra la caja. Ignora todo lo posterior. Habrá como máximo 1 000 datos antes del cierre. Usa Scanner. Puedes suponer que los tokens tienen el tipo indicado.

### Salida y reglas

De 1 a 10 000 inclusive es una venta válida. Cualquier otro valor anterior al cierre es un rechazo y corta la racha. Imprime en una línea ventas, rechazos, suma válida, media válida y mejor racha, separados por espacios. Media en céntimos con dos decimales y coma, o 0,00 sin ventas. No añadas mensajes de consola.

### Requisitos

Usa while sin for, arrays ni break. Lee cada dato una sola vez, garantiza el avance incluso tras un rechazo y excluye el centinela. Mantén contadores, acumulador y racha máxima durante el recorrido.

### Evaluación sobre 10

- Condición de salida y avance · 4 pt.
- Contadores, suma y rachas · 3 pt.
- Media decimal y caja vacía · 2 pt.
- Claridad del recorrido · 1 pt.

### Casos de prueba

Entrada `-1`

Salida esperada

```text
0 0 0 0,00 0
```

Entrada `0 -2 10001 -1`

Salida esperada

```text
0 3 0 0,00 0
```

Entrada `1 10000 -1 8`

Salida esperada

```text
2 0 10001 5000,50 2
```

Entrada `2 3 0 4 5 6 -1`

Salida esperada

```text
5 1 20 4,00 3
```

Este README sustituye al comentario inicial de la plantilla.

## Entrega

Completa `Reto06.java` respetando el nombre de la clase pública. En la terminal, dentro de esta carpeta:

```bash
javac Reto06.java
java Reto06
```

Prueba varias entradas y revisa la salida. Guarda, haz commit y push; después solicita la corrección desde Java Lab. Para ejercicios adicionales, añade archivos con nombres de clase únicos.
