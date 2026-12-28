# Clase 5 · Bloques y ámbito

## Taquilla de cine · 4/5

Calcula el total de una reserva para personas de la misma edad. Aplica la tarifa por edad y, si corresponde, un descuento de grupo.

### Entrada

Tres enteros en orden, edad (0–120), entradas (1–8) y sesión (1 normal, 2 estreno). Si algún valor está fuera de rango, muestra INVALIDO y termina. Usa Scanner. Puedes suponer que los tokens tienen el tipo indicado.

### Salida y reglas

Cada entrada cuesta 5 € hasta los 17 años, 10 € de 18 a 64, y 6 € desde los 65. En estreno añade 2 € por entrada. Desde 4 entradas descuenta el 10 % del total, incluido el suplemento. Imprime solo el total en euros con dos decimales y coma. No añadas mensajes de consola.

### Requisitos

Lee con Scanner. En el camino válido declara double resultado sin inicializar antes de la cadena if / else if / else de tarifas. Asígnale un valor en cada rama. Usa una variable local solo dentro del bloque del descuento y modifica el resultado exterior sin redeclararlo. Imprime el total una sola vez después de los condicionales de precio.

### Evaluación sobre 10

- Ámbito e inicialización en todas las ramas · 4 pt.
- Tarifas y orden de las operaciones · 3 pt.
- Validación y formato español · 2 pt.
- Sangría y nombres claros · 1 pt.

### Casos de prueba

Entrada `17 3 1`

Salida esperada

```text
15,00
```

Entrada `18 4 2`

Salida esperada

```text
43,20
```

Entrada `64 1 1`

Salida esperada

```text
10,00
```

Entrada `65 4 1`

Salida esperada

```text
21,60
```

Entrada `120 8 2`

Salida esperada

```text
57,60
```

Entrada `20 0 1`

Salida esperada

```text
INVALIDO
```

Entrada `20 2 3`

Salida esperada

```text
INVALIDO
```

Este README sustituye al comentario inicial de la plantilla.

## Entrega

Completa `Reto05.java` respetando el nombre de la clase pública. En la terminal, dentro de esta carpeta:

```bash
javac Reto05.java
java Reto05
```

Prueba varias entradas y revisa la salida. Guarda, haz commit y push; después solicita la corrección desde Java Lab. Para ejercicios adicionales, añade archivos con nombres de clase únicos.
