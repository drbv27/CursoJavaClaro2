package ejerciciosClase;

public class RecorrerArray {
    public static void main(String[] args) {
        String[] diasDeLaSemana = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        System.out.println("El array tiene " + diasDeLaSemana.length + " elementos.");

        // Usamos un bucle 'for' para recorrer cada elemento.
        // El índice 'i' irá desde 0 hasta 'length - 1'.
        for (int i = 0; i < diasDeLaSemana.length; i++) {
            System.out.println("Día en el índice " + i + ": " + diasDeLaSemana[i]);
        }
    }
}
