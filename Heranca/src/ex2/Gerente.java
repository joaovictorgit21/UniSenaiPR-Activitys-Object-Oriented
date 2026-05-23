package ex2;

public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, String cpf, double salarioBase, double bonus) {
        super(nome, cpf, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonus;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Bônus: R$ %.2f%n", bonus);
    }
}
