package aula03.Q01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a matrícula: ");
        int matricula = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o nome completo: ");
        String nome = sc.nextLine();

        System.out.print("Digite o salário bruto: ");
        double salarioBruto = sc.nextDouble();

        Funcionario funcionario = new Funcionario(matricula, nome, salarioBruto);

        funcionario.exibirContracheque();

        sc.close();
    }
}
