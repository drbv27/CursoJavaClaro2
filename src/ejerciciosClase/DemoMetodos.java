package ejerciciosClase;

public class DemoMetodos {

    // El méthod 'main' es donde comienza la ejecución del programa.
    public static void main(String[] args) {
        System.out.println("Llamando al método saludar desde main...");
        saludar(); // Esto es una "invocación" o "llamada" al méthod.

        System.out.println("\nVolvimos al main. Ahora llamaremos al méhod despedir.");
        despedir();
    }

    /**
     * Define un méthod simple que no recibe datos y no devuelve ningún valor (void).
     * Su única función es imprimir un saludo en la consola.
     */
    public static void saludar() {
        System.out.println("-------------------------------------");
        System.out.println("¡Hola! Bienvenido al programa.");
        System.out.println("Esta es nuestra segunda clase de Java.");
        System.out.println("-------------------------------------");
    }

    /**
     * Define otro méthod simple para imprimir una despedida.
     */
    public static void despedir() {
        System.out.println("Gracias por participar. ¡Hasta luego!");
    }
}