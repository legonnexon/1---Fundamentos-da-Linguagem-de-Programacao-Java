import java.util.Scanner;

public class AtividadeUm {

    public void um() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ola qual seu nome!");
        System.out.print("Escreva seu nome:");
        String nome = scanner.nextLine();

        System.out.printf("Legal %s! Qual seu ano de nascimento?\n", nome);
        System.out.print("Informe o ano que nasceu:");
        int ano = scanner.nextInt();        

        System.out.printf("Ola %s voce tem %s anos\n", nome, 2025 - ano);
    }

}
