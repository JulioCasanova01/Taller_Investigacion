# README

## Ejercicios de Sintaxis Estructurada Simplificada en Java



### Descripción General

Este repositorio contiene 5 ejercicios (`ejercicio_1` a `ejercicio_5`) que comparan, mediante comentarios, la **forma tradicional** de escribir código estructurado en Java frente a su **forma abreviada** equivalente. Todos los ejercicios se encuentran dentro del paquete `src` y no requieren Scanner ni entrada de datos por consola, ya que trabajan con valores predefinidos en el propio código.



### Requisitos

- JDK instalado (versión 8 o superior).
- Un IDE o editor de texto (Eclipse, IntelliJ, VS Code, NetBeans) o simplemente la terminal.
- Estructura de carpetas con el paquete `src` correctamente creado.



### Estructura de los Ejercicios


#### ejercicio_1.java — Declaración Múltiple de Variables

**Propósito**
Comparar la declaración de variables una por una contra la declaración de varias variables del mismo tipo en una sola línea, separadas por comas.

**Forma tradicional (comentada)**
```java
int suma = 0;
int contador = 0;
int total = 0;
```

**Forma abreviada (implementada)**
```java
int suma = 0, contador = 0, total = 0;
```

**Explicación**
Ambas formas producen el mismo resultado: tres variables enteras inicializadas en 0. La diferencia está en que la forma abreviada agrupa la declaración en una sola instrucción, reduciendo líneas de código cuando las variables están relacionadas (por ejemplo, acumuladores o contadores de un mismo algoritmo).



#### ejercicio_2.java — Inicialización Directa de Arreglos

**Propósito**
Comparar la creación de un arreglo asignando cada posición manualmente contra la inicialización directa con llaves `{}`.

**Forma tradicional (comentada)**
```java
int[] numeros = new int[5];
numeros[0] = 10;
numeros[1] = 20;
numeros[2] = 30;
numeros[3] = 40;
numeros[4] = 50;
```

**Forma abreviada (implementada)**
```java
int[] numeros = {10, 20, 30, 40, 50};
```

**Explicación**
La forma tradicional requiere reservar el espacio del arreglo con `new int[5]` y luego asignar cada valor por índice, lo que implica 6 líneas de código. La forma abreviada logra el mismo resultado en una sola línea, siendo ideal cuando los valores del arreglo ya se conocen de antemano.



#### ejercicio_3.java — For con Múltiples Variables de Control

**Propósito**
Comparar el uso de dos variables externas controladas manualmente en un `while` contra su integración directa dentro de un ciclo `for`.

**Forma tradicional (comentada)**
```java
int i = 0;
int j = arreglo.length - 1;
while (i < j) {
    System.out.println(arreglo[i] + " - " + arreglo[j]);
    i++;
    j--;
}
```

**Forma abreviada (implementada)**
```java
for (int i = 0, j = arreglo.length - 1; i < j; i++, j--) {
    System.out.println(arreglo[i] + " - " + arreglo[j]);
}
```

**Explicación**
Este ejercicio recorre el arreglo `{10, 20, 30, 40, 50}` desde ambos extremos hacia el centro, imprimiendo pares de valores opuestos. La forma tradicional necesita declarar `i` y `j` fuera del bucle y actualizarlas manualmente dentro del `while`. La forma abreviada centraliza la inicialización (`i = 0, j = arreglo.length - 1`) y la actualización (`i++, j--`) directamente en la cabecera del `for`, usando comas para manejar ambas variables al mismo tiempo.

**Salida esperada**
```
10 - 50
20 - 40
```



#### ejercicio4.java — Switch con Fall-through (Agrupación de Casos)

**Propósito**
Comparar una condición `if` con operador lógico `||` contra un `switch` que agrupa varios `case` sin `break` entre ellos para compartir el mismo resultado.

**Forma tradicional (comentada, con if repetido)**
```java
int dia = 6;
if (dia == 6 || dia == 7) {
    System.out.println("Fin de semana");
}
```

**Forma abreviada (implementada, switch con fall-through)**
```java
switch (dia) {
    case 6:
    case 7:
        System.out.println("Fin de semana");
        break;
    default:
        System.out.println("Día laboral");
}
```

**Explicación**
Con `dia = 6`, ambas estructuras imprimen `"Fin de semana"`. La diferencia es que el `if` con `||` solo evalúa esa condición puntual, mientras que el `switch` agrupa los casos 6 y 7 (al no tener `break` entre ellos, el flujo "cae" del case 6 al case 7) y además cubre explícitamente el resto de los días mediante `default`, siendo más escalable si se quisieran agregar más días o categorías.

**Nota importante**
En este ejercicio ambas estructuras se ejecutan en el mismo `main`, por lo que el programa imprime dos veces "Fin de semana" (una por el `if` y otra por el `switch`), ya que no son alternativas excluyentes sino una comparación demostrativa.



#### ejercicio_5.java — Matrices con Inicialización Anidada

**Propósito**
Comparar la creación de una matriz reservando espacio y asignando cada celda manualmente contra su inicialización directa con llaves anidadas.

**Forma tradicional (comentada)**
```java
int[][] matriz = new int[2][3];
matriz[0][0] = 1;
matriz[0][1] = 2;
matriz[0][2] = 3;
matriz[1][0] = 4;
matriz[1][1] = 5;
matriz[1][2] = 6;
```

**Forma abreviada (implementada)**
```java
int[][] matriz = {
    {1, 2, 3},
    {4, 5, 6}
};
```

**Explicación**
La forma tradicional requiere 7 líneas para crear una matriz de 2 filas por 3 columnas y llenar cada posición individualmente. La forma abreviada logra el mismo resultado en una sola instrucción, usando llaves anidadas donde cada subconjunto `{}` representa una fila completa de la matriz.



### Tabla Resumen

| Ejercicio | Archivo | Tema | Sintaxis Clave |
|---|---|---|---|
| 1 | `ejercicio_1.java` | Declaración múltiple de variables | `int a = 0, b = 0, c = 0;` |
| 2 | `ejercicio_2.java` | Inicialización directa de arreglos | `int[] arr = {10, 20, 30, 40, 50};` |
| 3 | `ejercicio_3.java` | For con múltiples variables | `for (int i=0, j=n; i<j; i++, j--)` |
| 4 | `ejercicio4.java` | Switch con fall-through agrupado | `case 6: case 7: ... break;` |
| 5 | `ejercicio_5.java` | Matrices con llaves anidadas | `int[][] m = {{1,2,3},{4,5,6}};` |


### Observaciones Finales

- Los ejercicios 1, 2 y 5 no imprimen nada en consola: su objetivo es únicamente mostrar la comparación entre la sintaxis tradicional y la abreviada al declarar/inicializar variables, arreglos y matrices.
- Los ejercicios 3 y 4 sí generan salida por consola, ya que involucran recorridos y condicionales que producen resultados visibles.
- Se recomienda descomentar la sección "Forma tradicional" de cada archivo y ejecutarla por separado (comentando la forma abreviada) para verificar que ambas producen el mismo resultado.
- El archivo `ejercicio4.java` tiene una inconsistencia de nombre respecto a los demás (no lleva guion bajo antes del número); se recomienda renombrarlo a `ejercicio_4.java` para mantener la convención de nombres del resto del proyecto.