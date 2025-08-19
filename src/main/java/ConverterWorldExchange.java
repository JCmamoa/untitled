import netscape.javascript.JSObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ConverterWorldExachange {

    private static final Scanner scanner = new Scanner(System.in);
    private static final HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) {
        int opcao;

        do {
            exibeMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (opcao) {
                case 1 -> executaConversao("USD", "BRL");
                case 2 -> executaConversao("EUR", "USD");
                case 3 -> executaConversao("GBP", "JPY");
                case 4 -> executaConversao("BRL", "EUR");
                case 5 -> executaConversao("USD", "MXN");
                case 6 -> executaConversao("EUR", "GBP");
                case 0 -> System.out.println("Encerrando o canbio...");
                    default -> System.out.println("Opcao invalida... Tente novamente ");
            }
        } while (opcao != 0);
    }

    private static void exibeMenu() {
        System.out.println("\n*** Converter World Exchange ***");
        System.out.println("1. Dolar (USD) -> Real (BRL)");
        System.out.println("2. Euro (EUR) -> Dolar (USD)");
        System.out.println("3. Libra (GBP) -> Iene (JPY)");
        System.out.println("4. Real (BRL) -> Euro (EUR)");
        System.out.println("5. Dolar (USD) -> Peso Mexico (MXN)");
        System.out.println("6. Euro (EUR) -> Libra (GBP)");
        System.out.println("0. Sair");
        System.out.println("Escolha uma Opcao: ");
    }

    private static void executaConversao(String from, String to) {
        System.out.printf("Digite o Valor em %s: ", from);
        double valor = scanner.nextDouble();

        try {
            double converte = obterConversao(from, to, valor);
            System.out.printf("💱 %.2f %s equivalem a %.2f %s\n", valor, from, converte, to);
        } catch (Exception e) {
            System.out.println("Erro ao converter moeda: " + getMenssage());
        }
    }

    private static double obterConversao(String from, String to, double amount )
            throws IOException, InterruptedException {
          String url = String.format("https://api.exchangerate.host/convert?from=%s&to=%s&amount=%.2f", from, to, amount));
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JSONObject json = new JSONObject(response.body());
        return json.getDouble("result");
    }

}
