import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            System.out.print("Por favor, ingresa tu nombre: ");
            String nombre = s.nextLine();
            System.out.print("Por favor, ingresa tu edad: ");
            while (!s.hasNextInt()) { System.out.print("Entrada inválida. Por favor, ingresa un número entero para la edad: "); s.next(); }
            int edad = s.nextInt();
            
            if (edad >= 18) System.out.println("¡Bienvenido, " + nombre + "!");
            else {
                int anos = 18 - edad;
                System.out.println("Hola, " + nombre + ". Te faltan " + anos + (anos == 1 ? " año" : " años") + " para ser mayor de edad.");
            }
        }
    }
}
