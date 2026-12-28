# Clase 10 · Referencias y memoria

## Inventario y copia de seguridad · 5/5

Demuestra qué cambios se comparten al crear un alias, copiar un array y reasignar una referencia.

### Entrada

Lee n de 1 a 20, luego n cantidades enteras de 0 a 999 y dos índices i y j de 0 a n−1. Pueden coincidir. Si n es inválido, termina sin leer más. Ante cualquier valor fuera de rango imprime INVALIDO y termina. Usa Scanner. Puedes suponer que los tokens tienen el tipo indicado.

### Salida y reglas

Crea original con las cantidades, alias apuntando al mismo array y copia independiente del estado inicial. Suma 10 en i mediante alias. Después reasigna alias a copia y suma 1 en j mediante alias. Imprime cinco líneas en orden, original, copia, alias, original == alias y copia == alias. Cada array va sin corchetes, con un espacio entre valores. Usa true o false. No añadas mensajes de consola.

### Requisitos

Crea la copia en un método que devuelva un array nuevo, sin reconstruirlo desde la entrada. Compara referencias con ==. Explica en comentarios qué variables apuntan al mismo objeto antes y después de reasignar y por qué el array devuelto sigue accesible al terminar el método.

### Evaluación sobre 10

- Alias, copia independiente y reasignación · 4 pt.
- Orden de mutaciones y comparaciones · 3 pt.
- Índices coincidentes y validación · 2 pt.
- Explicación del tiempo de vida · 1 pt.

### Casos de prueba

Entrada `3 2 4 6 0 2`

Salida esperada

```text
12 4 6
2 4 7
2 4 7
false
true
```

Entrada `1 0 0 0`

Salida esperada

```text
10
1
1
false
true
```

Entrada `2 8 9 1 1`

Salida esperada

```text
8 19
8 10
8 10
false
true
```

Entrada `2 1 2 0 2`

Salida esperada

```text
INVALIDO
```

Entrada `21`

Salida esperada

```text
INVALIDO
```

Este README sustituye al comentario inicial de la plantilla.

## Entrega

Completa `Reto10.java` respetando el nombre de la clase pública. En la terminal, dentro de esta carpeta:

```bash
javac Reto10.java
java Reto10
```

Prueba varias entradas y revisa la salida. Guarda, haz commit y push; después solicita la corrección desde Java Lab. Para ejercicios adicionales, añade archivos con nombres de clase únicos.
