import java.util.Scanner;

public class AtividadeTres {

    public void tres() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja bem vindo ao Calculo Exato do Seu Retangulo 2000");
        System.out.println("Vamos calcular a area do seu retangulo");

        System.out.print("Comece informando a base do retangulo:");
        var base = scanner.nextInt();
        System.out.print("Agora informe a altura do retangulo:");
        var altura = scanner.nextInt();

        System.out.printf("Legal! A area do seu Retangulo e de %s\n", base*altura);
    }

}
