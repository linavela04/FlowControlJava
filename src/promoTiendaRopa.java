import java.util.Locale;
import java.util.Scanner;

public class promoTiendaRopa {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qué tipo de prenda deseas comprar? (Camisa, pantalón o chaqueta)");
        String tipoPrenda = scanner.nextLine().toLowerCase();



        double costoPrenda = 0;

        if (tipoPrenda.equals("camisa")) {
            costoPrenda = 50000;
        } else if (tipoPrenda.equals("pantalon")) {
            costoPrenda = 90000;
        } else if (tipoPrenda.equals("chaqueta")) {
            costoPrenda = 120000;
        } else {
            System.out.println("Prenda no disponible :(");
            scanner.close();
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
