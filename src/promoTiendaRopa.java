
import java.util.Scanner;

public class promoTiendaRopa {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qué tipo de prenda deseas comprar? (Camisa, pantalón o chaqueta)");
        String tipoPrenda = scanner.nextLine().toLowerCase();



        double costoPrenda;

        switch (tipoPrenda.toLowerCase()) {
            case "camisa":
                costoPrenda = 50000;
                break;
            case "pantalon":
                costoPrenda = 90000;
                break;
            case "chaqueta":
                costoPrenda = 120000;
                break;
            default:
                System.out.println("Prenda no disponible :(");
                return;
        }

        System.out.println("¿Cuántas prendas deseas comprar?");
        int numeroPrendas = scanner.nextInt();
        double total = costoPrenda * numeroPrendas;

        if (numeroPrendas > 5) {
            total = total*0.85;
        }

        System.out.println("Tu total es: $" + total);
        scanner.close();

    }


}
