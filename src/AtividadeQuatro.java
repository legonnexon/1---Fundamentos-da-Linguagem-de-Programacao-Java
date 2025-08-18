import java.util.Scanner;

public class AtividadeQuatro {
    public void quatro() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ola seja bem vindo a Discrepancia de Idade Suprema 3000");
        System.out.println("O sistema deve conter 2 idades de pessoas distintas!");

        System.out.print("\nComece informando a idade de menor valor:");
        var prmIdade = scanner.nextInt();
        System.out.print("Agora informe a idade de maior valor:");
        var sgdIdade = scanner.nextInt();

        System.out.printf("\nA diferencia entre a idade de voces sao de %s anos!\n", sgdIdade-prmIdade);
    }
}
