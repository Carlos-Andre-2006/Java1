package aula02.Q02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a matrícula do funcionário: ");
        String matricula = sc.nextLine();

        System.out.print("Digite o nome completo do funcionário: ");
        String nome = sc.nextLine();

        System.out.print("Digite o salário bruto: R$ ");
        double salarioBruto = sc.nextDouble();

        double descontoINSS = salarioBruto * 0.15;

        double salarioLiquido = salarioBruto - descontoINSS;

        System.out.println("\n===== CONTRACHEQUE =====");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome completo: " + nome);
        System.out.printf("Salário Bruto: R$ %.2f\n", salarioBruto);
        System.out.printf("Dedução INSS: R$ %.2f\n", descontoINSS);
        System.out.printf("Salário Líquido: R$ %.2f\n", salarioLiquido);
        System.out.println("========================");

        sc.close();
    }
}
