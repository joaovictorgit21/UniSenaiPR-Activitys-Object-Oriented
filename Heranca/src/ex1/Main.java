package ex1;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== EXERCÍCIO 1: Veículos ==========\n");

        Carro carro = new Carro("Toyota", "Corolla", 2023, 4);
        carro.acelerar(60);
        carro.acelerar(40);
        carro.frear(30);
        carro.exibirDados();

        System.out.println();

        Moto moto = new Moto("Honda", "CB 500", 2022, true);
        moto.acelerar(80);
        moto.frear(100); // testa não ficar negativa
        moto.exibirDados();

        System.out.println();

        Caminhao caminhao = new Caminhao("Volvo", "FH 540", 2021, 25.5);
        caminhao.acelerar(90);
        caminhao.frear(20);
        caminhao.exibirDados();
    }
}
