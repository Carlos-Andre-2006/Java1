package aula03.Q02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        Aluno aluno = new Aluno(nome, nota1, nota2);

        // Saída
        System.out.println("\nAluno: " + aluno.getNome());
        System.out.printf("Média: %.2f\n", aluno.calcularMedia());
        System.out.println("Situação: " + aluno.verificarSituacao());

        scanner.close();
    }
}
