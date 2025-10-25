import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o número da conta");
        int numeroConta = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Informe o número da agência");
        String numeroAgencia = scanner.nextLine();

        System.out.println("Informe seu nome");
        String nomeCliente = scanner.nextLine();

        System.out.println("Informe o saldo inicial");
        double saldo = scanner.nextDouble();

        String mensagemFinal = String.format(
            "Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque.",
            nomeCliente, numeroAgencia, numeroConta, saldo
        );

        System.out.println(mensagemFinal);
    }
}
