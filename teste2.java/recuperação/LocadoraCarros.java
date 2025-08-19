import java.util.Scanner;

public class LocadoraCarros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ler os dados da locação
        System.out.print("Digite o modelo do carro alugado:");
        String modelo = scanner.nextLine();

        System.out.print("Digite a quantidade de dias da locação: ");
        int diasLocacao = scanner.nextInt();
        System.out.print("Digite o valor da diária da locação: ");
        double valorDiaria = scanner.nextDouble();

        System.out.print("Digite a quantidade de Km percorridos: ");
        double kmPercorridos = scanner.nextDouble();

        // Calcular o preço total da locação
        double precoTotal = calcularPrecoTotal(diasLocacao, valorDiaria, kmPercorridos);

        // Exibir modelo do carro e valor total a pagar
        System.out.println("\nModelo do carro: " + modelo);
        System.out.println("Valor total a pagar: R$" + precoTotal);

        scanner.close();
    }

    public static double calcularPrecoTotal(int diasLocacao, double valorDiaria, double kmPercorridos) {
        double precoTotal = (diasLocacao * valorDiaria) + (0.79 * kmPercorridos);
        return precoTotal;
    }
}

