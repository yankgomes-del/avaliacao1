import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Conversão de Temperatura ===");
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = sc.nextDouble();

// Fórmulas de conversão
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        double kelvin = celsius + 273.15;

// Exibição dos resultados
        System.out.println("\n=== Resultados ===");
        System.out.println("Temperatura em Celsius: " + celsius + " °C");
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Temperatura em Kelvin: " + kelvin + " K");
    }
}