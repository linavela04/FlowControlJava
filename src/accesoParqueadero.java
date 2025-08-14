import java.util.Scanner;

public class accesoParqueadero {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("¿Qué tipo de vehiculo trae? (carro, moto, bicicleta)");
        String tipoVehiculo = scanner.nextLine().toLowerCase();

        System.out.println("Hora de llegada: (Formato de 24 horas)");
        int horaLlegada = scanner.nextInt();

        double costoInicial;

        switch (tipoVehiculo.toLowerCase()) {
            case "carro":
                costoInicial = 10000;
                break;
            case "moto":
                costoInicial = 5000;
                break;
            case "bicicleta":
                costoInicial = 2000;
                break;
            default:
                System.out.println("Vehículo iválido.");
                return;
        }
        if (horaLlegada > 20) {
            costoInicial = (costoInicial* 0.20) + costoInicial;
        }
        System.out.println("El costo total del parqueo es:" + costoInicial);
        scanner.close();
    }
}
