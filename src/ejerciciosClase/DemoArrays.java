package ejerciciosClase;

public class DemoArrays {
    public static void main(String[] args) {
        // Declaramos y creamos un array de 5 números enteros en un solo paso.
        // Se crean 5 espacios, con ÍNDICES que van del 0 al 4.
        int[] edades = new int[5];

        // Asignamos valores a los espacios usando su índice.
        edades[0] = 25; // El primer elemento está en el índice 0
        edades[1] = 32;
        edades[2] = 45;
        edades[3] = 28;
        edades[4] = 30; // El último elemento está en el índice 4 (tamaño - 1)

        // Accedemos a un valor usando su índice.
        System.out.println("La edad en la segunda posición (índice 1) es: " + edades[1]);

        // La propiedad .length nos da el tamaño total del array.
        System.out.println("El tamaño del array es: " + edades.length);

        System.out.println("\nRecorriendo el array con un bucle for:");
        // El bucle for es perfecto para recorrer arrays.
        // El índice 'i' irá desde 0 hasta un valor menor que el tamaño del array.
        for (int i = 0; i < edades.length; i++) {
            System.out.println("Elemento en el índice " + i + ": " + edades[i]);
        }
    }
}