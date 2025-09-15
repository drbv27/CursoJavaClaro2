# Ejercicios Propuestos - Clase 2

Estos ejercicios te ayudarán a practicar los conceptos de métodos y arrays.

### Ejercicio 1: Calculadora con Métodos

**Objetivo:** Refactorizar (mejorar la estructura) la calculadora de la Clase 1 para que cada operación matemática sea un método separado.

**Requisitos:**
1.  Crea una clase `CalculadoraRefactorizada`.
2.  Dentro de la clase, crea cuatro métodos estáticos: `sumar(double a, double b)`, `restar(double a, double b)`, `multiplicar(double a, double b)` y `dividir(double a, double b)`. Cada método debe recibir dos números y devolver el resultado de la operación.
3.  En el método `main`, pide al usuario dos números.
4.  Llama a cada uno de los cuatro métodos con los números ingresados por el usuario y muestra los resultados de forma clara.

### Ejercicio 2: Búsqueda en Array

**Objetivo:** Crear un programa que determine si un número específico se encuentra dentro de un array predefinido.

**Requisitos:**
1.  En el método `main`, crea un array de `int` con al menos 10 números (ej: `{5, 12, 19, 23, ...}`).
2.  Pide al usuario que ingrese un número para buscar.
3.  Crea un método estático `buscarNumero(int[] array, int numeroABuscar)` que reciba el array y el número.
4.  El método debe recorrer el array. Si encuentra el número, debe devolver `true`. Si termina de recorrer el array y no lo encuentra, debe devolver `false`.
5.  En `main`, llama a este método y, basándote en el resultado booleano, imprime un mensaje que diga "El número [X] fue encontrado." o "El número [X] no fue encontrado.".