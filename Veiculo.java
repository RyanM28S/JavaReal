public abstract class Veiculo {
    int velocidadeAtual;

    public void acelerar(int aumento) {
        velocidadeAtual = velocidadeAtual + aumento;
        System.out.println("Acelerando.  Velocidade Atual:"  + velocidadeAtual + "km/h");

    }

    public void frear(int diminuicao) {
    velocidadeAtual = velocidadeAtual - diminuicao;
    System.out.println("Freando. Velocidade Atual: " +  velocidadeAtual + "km/h");
    }

    public abstract void emitirSom();
}
