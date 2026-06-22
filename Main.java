import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String nombre = pedirNombre(scanner);
        int edad = pedirEdad(scanner);
        
        verificarEdad(nombre, edad);
        
        scanner.close();
    }
    
    /**
     * Solicita al usuario su nombre y lo devuelve.
     */
    public static String pedirNombre(Scanner scanner) {
        System.out.print("Por favor, ingresa tu nombre: ");
        return scanner.nextLine();
    }
    
    /**
     * Solicita al usuario su edad y la devuelve como entero.
     */
    public static int pedirEdad(Scanner scanner) {
        System.out.print("Por favor, ingresa tu edad: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada inválida. Por favor, ingresa un número entero para la edad: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    /**
     * Verifica si el usuario es mayor de edad e imprime el mensaje correspondiente.
     */
    public static void verificarEdad(String nombre, int edad) {
        if (edad >= 18) {
            System.out.println("¡Bienvenido, " + nombre + "!");
        } else {
            int anosFaltantes = 18 - edad;
            System.out.println("Hola, " + nombre + ". Te faltan " + anosFaltantes + 
                             (anosFaltantes == 1 ? " año" : " años") + " para ser mayor de edad.");
        }
    }
}
