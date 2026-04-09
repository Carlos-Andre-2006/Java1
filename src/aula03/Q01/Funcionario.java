package aula03.Q01;

public class Funcionario {
    private int matricula;
    private String nome;
    private double salarioBruto;

    public Funcionario(int matricula, String nome, double salarioBruto) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBruto = salarioBruto;
    }

    public double calcularINSS() {
        return salarioBruto * 0.15;
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularINSS();
    }

    public void exibirContracheque() {
        System.out.println("\n--- CONTRACHEQUE ---");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome completo: " + nome);
        System.out.printf("Salário Bruto: R$ %.2f\n", salarioBruto);
        System.out.printf("Dedução INSS: R$ %.2f\n", calcularINSS());
        System.out.printf("Salário Líquido: R$ %.2f\n", calcularSalarioLiquido());
    }
}
