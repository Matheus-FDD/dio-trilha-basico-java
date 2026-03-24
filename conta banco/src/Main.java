
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        String agencia,cliente;
        double saldo;
        System.out.println("Por favor, digite o número da Agência!");
        numero = sc.nextInt();
        System.out.println("Digite sua Agência!");
        agencia = sc.next();
        System.out.println("Digite seu nome: ");
        String nome = sc.next();
        cliente = sc.next();
        System.out.println("Digite seu saldo: ");
        saldo = sc.nextDouble();
        System.out.println("Olá " + nome + " "+ cliente +", obrigado por criar uma conta em nosso banco, sua agência é "+ agencia + ", conta "+numero +" e seu saldo "+saldo+" já está disponível para saque");



        sc.close();
    }
}