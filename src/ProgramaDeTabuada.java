import java.util.Scanner;

public class ProgramaDeTabuada {

    // Método da tabuada com while
    public static void calcularTabuada(int numero) {
        System.out.println("\nTabuada do " + numero + ":");
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }
    }

    // Método do menu com do-while
    public static void exibirMenu(Scanner scanner) {
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Continuar");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Digite uma palavra ou frase: ");
                String frase = scanner.nextLine();
                System.out.println("Você digitou: " + frase);
            } else if (opcao == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 2);
    }

    // Método principal
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();

        calcularTabuada(numero);

        exibirMenu(scanner);

        scanner.close();
    }
}