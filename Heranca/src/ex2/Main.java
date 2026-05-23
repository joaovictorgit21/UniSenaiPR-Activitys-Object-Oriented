package ex2;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== EXERCÍCIO 2: Funcionários ==========\n");

        Gerente gerente = new Gerente("Ana Lima", "111.222.333-44", 8000.00, 2500.00);
        gerente.exibirDados();

        System.out.println();

        Desenvolvedor dev = new Desenvolvedor("Carlos Souza", "555.666.777-88", 6500.00, "Java");
        dev.exibirDados();

        System.out.println();

        Estagiario estagiario = new Estagiario("Pedro Costa", "999.000.111-22", 120, 15.00);
        estagiario.exibirDados();
    }
}
