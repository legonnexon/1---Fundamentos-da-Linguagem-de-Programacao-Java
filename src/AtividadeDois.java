import java.util.Scanner;

public class AtividadeDois {
    public void dois() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem vindo ao Calculo de Ladinho do Quadrado");
        System.out.println("Conhecido como CLQ");
        System.out.print("Comece informando o ladinho do seu quadrado:");
        var ladoQuadrado = scanner.nextInt();

        System.out.printf("A area do seu quadrado e de %s\n", ladoQuadrado*ladoQuadrado);
    }
}
