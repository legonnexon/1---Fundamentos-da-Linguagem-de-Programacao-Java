/*
1 Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"

2 Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

3 Escreva um código que receba a base e a altura de um retângulo, calcule sua área e exiba na tela

4 Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
 */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        var atv1 = new AtividadeUm();
        int choice = -1;
        while (true) {
            System.out.println("=========BEM VINDO=========");
            System.out.println("1: Primeira atividade");
            System.out.println("2: Segunda atividade");
            System.out.println("3: Terceira atividade");
            System.out.println("4: Quarta atividade");
            System.out.println("0: Sair");
            System.out.println("===========================");
            
            choice = scanner.nextInt();

            if (choice != 0) {
                switch (choice) {
                    case 1:
                        atv1.um();
                        break;
                    case 2:
                        var atv2 = new AtividadeDois();
                        atv2.dois();
                        break;
                    case 3:
                        var atv3 = new AtividadeTres();
                        atv3.tres();
                        break;
                    case 4:
                        var atv4 = new AtividadeQuatro();
                        atv4.quatro();
                        break;
                    default:
                        break;
                }
            } else {
                break;
            }
        }
        scanner.close();
    }
}