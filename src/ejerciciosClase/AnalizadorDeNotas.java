package ejerciciosClase;

public class AnalizadorDeNotas {
    public static void main(String[] args) {
        double[] notas = {85.5, 90.0, 78.5, 95.5, 69.0, 100.0};

        // Llamamos a nuestros métodos de utilidad y guardamos los resultados
        double promedio = calcularPromedio(notas);
        double notaAlta = encontrarNotaMasAlta(notas);

        System.out.println("El promedio de las notas es: " + promedio);
        System.out.println("La nota más alta es: " + notaAlta);
    }

    /**
     * Calcula el promedio de un array de notas.
     * @param arrayDeNotas El array con las notas a promediar.
     * @return El promedio como un valor double.
     */
    public static double calcularPromedio(double[] arrayDeNotas) {
        double sumaTotal = 0;
        // Recorremos el array para sumar todos sus valores
        for (int i = 0; i < arrayDeNotas.length; i++) {
            sumaTotal = sumaTotal + arrayDeNotas[i];
        }
        return sumaTotal / arrayDeNotas.length;
    }

    /**
     * Encuentra el valor más alto en un array de notas.
     * @param arrayDeNotas El array con las notas.
     * @return El valor más alto encontrado.
     */
    public static double encontrarNotaMasAlta(double[] arrayDeNotas) {
        // Empezamos asumiendo que el primer elemento es el más alto
        double masAlta = arrayDeNotas[0];
        // Recorremos el resto del array para comparar
        for (int i = 1; i < arrayDeNotas.length; i++) {
            if (arrayDeNotas[i] > masAlta) {
                // Si encontramos un valor más alto, lo guardamos
                masAlta = arrayDeNotas[i];
            }
        }
        return masAlta;
    }
}