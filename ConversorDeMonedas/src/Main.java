import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== CONVERSOR DE MONEDAS =====");
        System.out.print("Ingrese moneda base (ej: USD,ARS,EUR): ");
        String monedaBase = scanner.nextLine().toUpperCase();

        ApiService apiService = new ApiService();
        MonedaResponse response = apiService.obtenerMonedas(monedaBase);

        if (response == null) {
            System.out.println("Error al obtener datos.");
            return;
        }

        System.out.println("\nMoneda base: " + response.getBase_code());

        System.out.print("\nConvertir a moneda (ej: ARS, EUR) o ENTER para todas: ");
        String filtro = scanner.nextLine().toUpperCase();

        System.out.println("\n===== RESULTADOS =====");

        System.out.printf("%-10s | %-10s\n", "Moneda", "Valor");
        System.out.println("-----------------------------");

        for (Map.Entry<String, Double> entry :
                response.getConversion_rates().entrySet()) {

            if (filtro.isEmpty() || entry.getKey().equals(filtro)) {
                System.out.printf("%-10s | %-10.2f\n",
                        entry.getKey(), entry.getValue());
            }
        }

        scanner.close();
    }
}