package aula01.Q03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double n3 = sc.nextDouble();

        double media = (n1 + n2 + n3) / 3;

        System.out.println("Média: " + media);

        if (media >= 70) {
            System.out.println("Aluno APROVADO");
        } else if (media < 40) {
            System.out.println("Aluno REPROVADO");
        } else {
            System.out.println("Aluno na FINAL");
        }

        sc.close();
    }
}
