package ex1;

public class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;
    protected int velocidadeAtual;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    public void acelerar(int velocidade) {
        this.velocidadeAtual += velocidade;
        System.out.println("Acelerando... Velocidade atual: " + velocidadeAtual + " km/h");
    }

    public void frear(int velocidade) {
        this.velocidadeAtual = Math.max(0, this.velocidadeAtual - velocidade);
        System.out.println("Freando... Velocidade atual: " + velocidadeAtual + " km/h");
    }

    public void exibirDados() {
        System.out.println("=== Dados do Veículo ===");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Velocidade Atual: " + velocidadeAtual + " km/h");
    }
}
