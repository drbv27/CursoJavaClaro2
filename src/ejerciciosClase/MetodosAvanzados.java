package ejerciciosClase;

public class MetodosAvanzados {
    public static void main(String[] args) {
        // Pasamos "Carlos" como argumento al método.
        // El método lo recibe en su parámetro 'nombre'.
        saludoPersonalizado("Carlos");

        // Llamamos al método 'calcularAreaRectangulo' y guardamos el valor que retorna.
        double area = calcularAreaRectangulo(10.5, 5.0);
        System.out.println("El área del rectángulo es: " + area);
    }

    // Este método recibe un parámetro String llamado 'nombre'
    public static void saludoPersonalizado(String nombre) {
        System.out.println("Hola " + nombre + ", ¡bienvenido!");
    }

    // Este método recibe dos 'double' y retorna un 'double'
    public static double calcularAreaRectangulo(double base, double altura) {
        double resultado = base * altura;
        return resultado; // Devuelve el valor calculado
    }
}

