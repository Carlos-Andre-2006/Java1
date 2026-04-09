package aula01.Q04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do salário: ");
        double salario = sc.nextDouble();

        if (salario <= 900) {
            System.out.println("Isento");
        } else if (salario <= 1500) {
            System.out.println("Desconto de 5%");
        } else if (salario <= 2500) {
            System.out.println("Desconto de 10%");
        } else {
            System.out.println("Desconto de 20%");
        }

        sc.close();
    }
}