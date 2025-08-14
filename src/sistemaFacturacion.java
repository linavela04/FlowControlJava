import java.util.Scanner;

public class sistemaFacturacion {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el total de la compra: ");
        double totalCompra = scanner.nextDouble();

        System.out.println("Ingrese la cantidad de productos que compró: ");
        int cantidadProductos = scanner.nextInt();

        System.out.println("¿Tiene membresia? (true/false)");
        boolean tieneMembresia = scanner.nextBoolean();

        if (tieneMembresia) {

            totalCompra = totalCompra*0.9;
        }
        if (cantidadProductos > 10){
            totalCompra = totalCompra* 0.95;
        }
        System.out.println("El total con descuentos es: " + totalCompra);

        scanner.close();
    }
}
