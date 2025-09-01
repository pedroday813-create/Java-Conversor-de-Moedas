import java.util.Scanner;
import java.text.DecimalFormat;

public class ConversorDeMoedas {

    public static void main(String[] args) {
        double taxaDeCambio = 0.1835806;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor em Reais: ");

        double valorEmReais = scanner.nextDouble();

        double valorEmDolares = valorEmReais * taxaDeCambio;

        DecimalFormat df = new DecimalFormat("#0.00");
        String valorEmDolaresFormatado = df.format(valorEmDolares);

        System.out.println("O valor em Dólares é: " + valorEmDolaresFormatado);

        System.out.println("-----------");
        System.out.println("Moeda de Origem: Real");
        System.out.println("Moeda de Destino: Dólar");
        System.out.println("----------------");
        System.out.println("RESULTADO");
        System.out.println("Taxa de Cambio: " + taxaDeCambio);
        System.out.println("O valor em Dólares é: " + valorEmDolaresFormatado);
        System.out.println("-------------");

        scanner.close();

    }
}















