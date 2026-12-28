# Clase 9 · Arrays y recorridos

## Registro de temperaturas · 5/5

Corrige una medición y resume la serie actualizada, incluidos los empates en el máximo.

### Entrada

Lee un entero n de 1 a 100, seguido de n temperaturas enteras entre −100 y 100, un índice desde 0 hasta n−1 y una temperatura de reemplazo en el mismo rango. Si n es inválido, termina sin pedir más datos. Imprime INVALIDO ante cualquier dato fuera de rango. Usa Scanner. Puedes suponer que los tokens tienen el tipo indicado.

### Salida y reglas

Sustituye el valor del índice indicado. Imprime en una línea máximo, primer índice del máximo, número de apariciones del máximo, media y cantidad de valores estrictamente superiores a la media sin redondear. Separa con espacios y muestra solo la media con dos decimales y coma. No añadas mensajes de consola.

### Requisitos

Guarda los datos en un int[] y modifica la posición antes de calcular. Inicializa el máximo con el primer elemento actualizado. Recorre usando length sin ordenar ni usar streams. Conserva los índices originales y evita la división entera.

### Evaluación sobre 10

- Creación, acceso y modificación segura · 4 pt.
- Máximo, empates y primer índice · 3 pt.
- Media, negativos y un solo dato · 2 pt.
- Recorridos claros · 1 pt.

### Casos de prueba

Entrada `4 -8 -2 -5 -2 0 -2`

Salida esperada

```text
-2 0 3 -2,75 3
```

Entrada `3 9 2 4 0 0`

Salida esperada

```text
4 2 1 2,00 1
```

Entrada `1 7 0 -4`

Salida esperada

```text
-4 0 1 -4,00 0
```

Entrada `3 2 2 2 1 2`

Salida esperada

```text
2 0 3 2,00 0
```

Entrada `2 1 2 2 4`

Salida esperada

```text
INVALIDO
```

Entrada `0`

Salida esperada

```text
INVALIDO
```

Este README sustituye al comentario inicial de la plantilla.

## Entrega

Completa `Reto09.java` respetando el nombre de la clase pública. En la terminal, dentro de esta carpeta:

```bash
javac Reto09.java
java Reto09
```

Prueba varias entradas y revisa la salida. Guarda, haz commit y push; después solicita la corrección desde Java Lab. Para ejercicios adicionales, añade archivos con nombres de clase únicos.
