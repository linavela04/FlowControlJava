import java.util.Scanner;

public class clasificacionMascotasVet {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qué tipo de animal traes a consulta? (perro, gato, ave u otro)");
        String tipoAnimal = scanner.nextLine().toLowerCase();

        System.out.println("¿Qué edad tiene el animal?");
        int edad = scanner.nextInt();

        String veterinario;

        switch (tipoAnimal.toLowerCase()) {
            case "perro":
                veterinario = "Carlos";
                if (edad > 5) {
                    System.out.println("Se recomienda vacunar al perro al ser mayor de 5 años.");
                }
                break;
            case "gato":
                veterinario = "Caro";
                if (edad > 5) {
                    System.out.println("Se recomienda vacunar al gato al ser mayor de 5 años.");
                }
                break;
            case "ave":
                veterinario = "Sara";
                break;
            default:
                veterinario = "Pedro";
                break;
        }

        System.out.println("El veterinario asignado para tu mascota es: " + veterinario);

        scanner.close();
    }
}
