package soluciones;

import java.util.Scanner;

public class BusquedaEnArray {

    public static void main(String[] args) {
        // 1. Array predefinido
        int[] numerosDisponibles = {5, 12, 19, 23, 33, 41, 56, 64, 78, 99};

        Scanner lector = new Scanner(System.in);
        // 2. Pedimos un número al usuario
        System.out.println("Introduce un número para buscar en el array:");
        int numeroBuscado = lector.nextInt();

        // 5. Llamamos al método de búsqueda
        boolean fueEncontrado = buscarNumero(numerosDisponibles, numeroBuscado);

        // Usamos un 'if' para mostrar el mensaje correspondiente
        if (fueEncontrado) {
            System.out.println("El número " + numeroBuscado + " SÍ fue encontrado.");
        } else {
            System.out.println("El número " + numeroBuscado + " NO fue encontrado.");
        }
    }

    /**
     * Busca un número dentro de un array de enteros.
     * @param array El array donde se buscará.
     * @param numeroABuscar El número a encontrar.
     * @return true si el número se encuentra, false en caso contrario.
     */
    public static boolean buscarNumero(int[] array, int numeroABuscar) {
        // Recorremos cada elemento del array
        for (int i = 0; i < array.length; i++) {
            // Si el elemento actual es el que buscamos...
            if (array[i] == numeroABuscar) {
                return true; // ...lo encontramos, devolvemos true y el método termina.
            }
        }
        // Si el bucle termina y nunca encontramos el número...
        return false; // ...devolvemos false.
    }
}