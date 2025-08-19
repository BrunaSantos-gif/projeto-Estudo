import java.util.Scanner;
// Projeto que indentifica o mes do ano através do switch//case
public class DespachanteValedCar{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número final da placa do veículo:");
        int finalPlaca = scanner.nextInt();

        if (finalPlaca >= 1 && finalPlaca <= 9) {
            switch (finalPlaca) {
                case 1:
                    System.out.println("Pagamento do IPVA até 30/04.");
                    break;
                case 2:
                    System.out.println("Pagamento do IPVA até 31/05.");
                    break;
                case 3:
                    System.out.println("Pagamento do IPVA até 30/06.");
                    break;
                case 4:
                    System.out.println("Pagamento do IPVA até 31/07.");
                    break;
                case 5:
                    System.out.println("Pagamento do IPVA até 31/08.");
                    break;
                case 6:
                    System.out.println("Pagamento do IPVA até 30/09.");
                    break;
                case 7:
                    System.out.println("Pagamento do IPVA até 31/10.");
                    break;
                case 8:
                    System.out.println("Pagamento do IPVA até 30/11.");
                    break;
                case 9:
                case 0:
                    System.out.println("Pagamento do IPVA até 31/12.");
                    break;
            }
        } else {
            System.out.println("Valor digitado está incorreto.");
        }

        scanner.close();
    }
}