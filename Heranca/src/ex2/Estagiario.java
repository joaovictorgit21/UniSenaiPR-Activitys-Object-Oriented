package ex2;

public class Estagiario extends Funcionario {
    private int horasTrabalhadas;
    private double valorHora;

    public Estagiario(String nome, String cpf, int horasTrabalhadas, double valorHora) {
        super(nome, cpf, 0);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabalhadas * valorHora;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Horas Trabalhadas: " + horasTrabalhadas + "h");
        System.out.printf("Valor por Hora: R$ %.2f%n", valorHora);
    }
}
