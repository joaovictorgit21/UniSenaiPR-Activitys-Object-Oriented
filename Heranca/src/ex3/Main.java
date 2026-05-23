package ex3;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== EXERCÍCIO 3: Contas Bancárias ==========\n");

        ContaCorrente cc = new ContaCorrente("Maria Oliveira", "001-23456", 1500.00, 29.90);
        cc.depositar(500.00);
        cc.sacar(200.00);
        cc.descontarTaxa();
        cc.exibirDados();

        System.out.println();

        ContaPoupanca cp = new ContaPoupanca("João Ferreira", "002-78901", 5000.00, 0.5);
        cp.depositar(1000.00);
        cp.aplicarRendimento();
        cp.sacar(300.00);
        cp.exibirDados();

        System.out.println();

        ContaSalario cs = new ContaSalario("Lucia Mendes", "003-45678", 0.00, "Tech Solutions Ltda");
        cs.receberSalario(3500.00);
        cs.sacar(1200.00);
        cs.exibirDados();
    }
}
