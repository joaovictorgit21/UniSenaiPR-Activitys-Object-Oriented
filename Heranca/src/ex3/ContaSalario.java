package ex3;

public class ContaSalario extends ContaBancaria {
    private String empresa;

    public ContaSalario(String titular, String numeroConta, double saldoInicial, String empresa) {
        super(titular, numeroConta, saldoInicial);
        this.empresa = empresa;
    }

    public void receberSalario(double valor) {
        saldo += valor;
        System.out.printf("Salário de R$ %.2f recebido de '%s'. Saldo atual: R$ %.2f%n",
                valor, empresa, saldo);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Empresa: " + empresa);
    }
}
