package ejerciciosClase;

public class DemoMetodosConParametros {

    public static void main(String[] args) {
        // Al llamar al método, le pasamos "argumentos" ("Ana" y "Carlos").
        saludoPersonalizado("Ana");
        saludoPersonalizado("Carlos");

        // Llamamos al método sumar y guardamos el resultado que 'retorna' en una variable.
        int resultadoSuma = sumar(10, 25);
        System.out.println("El resultado de la suma es: " + resultadoSuma);

        // También podemos usar el resultado directamente.
        System.out.println("El resultado de 5 + 7 es: " + sumar(5, 7));
    }

    /**
     * Este método recibe un parámetro de tipo String llamado 'nombre'.
     * Lo que se le pasa como argumento se usa dentro del método.
     * @param nombre El nombre de la persona a saludar.
     */
    public static void saludoPersonalizado(String nombre) {
        System.out.println("Hola, " + nombre + ". ¡Qué tengas un buen día!");
    }

    /**
     * Este método recibe dos parámetros 'int' y devuelve (returns) un 'int'.
     * @param a El primer número a sumar.
     * @param b El segundo número a sumar.
     * @return La suma de a y b.
     */
    public static int sumar(int a, int b) {
        int suma = a + b;
        // La palabra clave 'return' devuelve el valor y termina la ejecución del método.
        return suma;
    }
}