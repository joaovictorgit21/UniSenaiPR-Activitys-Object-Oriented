package ex3;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, String numeroConta, double saldoInicial, double taxaRendimento) {
        super(titular, numeroConta, saldoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimento() {
        double rendimento = saldo * (taxaRendimento / 100);
        saldo += rendimento;
        System.out.printf("Rendimento de R$ %.2f aplicado (%.2f%%). Saldo atual: R$ %.2f%n",
                rendimento, taxaRendimento, saldo);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Taxa de Rendimento: %.2f%% ao mês%n", taxaRendimento);
    }
}
