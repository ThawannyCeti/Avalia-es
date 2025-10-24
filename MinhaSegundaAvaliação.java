import java.util.Scanner;
public class MinhaSegundaAvaliação {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe a temperatura em Celsius (°C): ");
        double c = sc.nextDouble();
        double f = (c * 1.8) + 32;
        double k = c + 273.15;
        String resultado = String.format(
                "Temperatura em Celsius: %.2f °C%nTemperatura em Fahrenheit: %.2f °F%nTemperatura em Kelvin: %.2f K",
                c, f, k
        );
        System.out.println("\n" + resultado);
        sc.close();
    }

}
