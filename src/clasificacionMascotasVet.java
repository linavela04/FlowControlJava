import java.util.Scanner;

public class clasificacionMascotasVet {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qué tipo de animal traes a consulta? (perro, gato, ave u otro)");
        String tipoAnimal = scanner.nextLine().toLowerCase();

        System.out.println("¿Qué edad tiene el animal?");
        int edad = scanner.nextInt();

        String veterinario = "";

        if (tipoAnimal.equals("perro")) {
            veterinario = "Carlos";
            if (edad > 5) {
                System.out.println("Se recomienda vacunar al perro al ser mayor de 5 años.");
            }
        } else if (tipoAnimal.equals("gato")) {
            veterinario = "Caro";
            if (edad > 5) {
                System.out.println("Se recomienda vacunar al gato al ser mayor de 5 años.");
            }
        } else if (tipoAnimal.equals("ave")) {
            veterinario = "Sara";
        } else {
            veterinario = "Pedro";
        }

        System.out.println("El veterinario asignado para tu mascota es: " + veterinario);

        scanner.close();
    }
}
