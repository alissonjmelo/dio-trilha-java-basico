import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        int numero;
        String agencia;
        String nomeCliente;
        Double saldo;

        Scanner sc = new Scanner(System.in);

        System.out.println("Por favor Digite seu nome! ");
        System.out.print("Usuário: ");
        nomeCliente = sc.nextLine();

        System.out.println("Por favor digite o número da sua agencia!");
        System.out.print("Usuário: ");
        agencia = sc.nextLine();

        System.out.println("Por favor digite o numero de sua conta!");
        System.out.print("Usuário: ");
        numero = sc.nextInt();

        System.out.println("Por favor digite o seu saldo bancário!");
        System.out.println("Usuário: ");
        saldo = sc.nextDouble();

        System.out.println(
                     " Olá " +
                        nomeCliente +
                        ", obrigado por criar uma conta em nosso " +
                        "banco, sua agência é " + agencia +
                        ", conta " + numero +
                        " e seu saldo " + saldo +
                        " ja está disponível para saque.");

    }

}