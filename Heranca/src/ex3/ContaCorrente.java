package ex3;

public class ContaCorrente extends ContaBancaria {
    private double taxaManutencao;

    public ContaCorrente(String titular, String numeroConta, double saldoInicial, double taxaManutencao) {
        super(titular, numeroConta, saldoInicial);
        this.taxaManutencao = taxaManutencao;
    }

    public void descontarTaxa() {
        saldo -= taxaManutencao;
        System.out.printf("Taxa de manutenção de R$ %.2f descontada. Saldo atual: R$ %.2f%n", taxaManutencao, saldo);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Taxa de Manutenção: R$ %.2f/mês%n", taxaManutencao);
    }
}
