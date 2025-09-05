public class Carro extends Veiculo implements Ligavel {
    private String cor;
    private String modelo;
    private int velocidadeAtual;

    public Carro(String modeloDoCarro, String  corDoCarro) {
        this.modelo = modeloDoCarro;
        this.cor = corDoCarro;
        this.velocidadeAtual = 0;
    }

    public String getCor() {
        return this.cor;
    }
    
    public void setCor(String novaCor) {
        this.cor = novaCor;
    }
    
    public String getModelo() {
        return this.modelo;
    }

    public int getVelocidadeAtual() {
        return this.velocidadeAtual;
    }
    
    public void setVelocidadeAtual(int velocidade) {
        if (velocidade >= 0) {
            this.velocidadeAtual = velocidade;
        } else {
            System.out.println("A velocidade não pode ser negativa!");
        }
    }

    @Override
    public void ligar() {
        System.out.println("O carro esta ligado");
    }
    @Override
    public void desligar() {
        System.out.println("O carro esta desligado");
    }

    @Override
    public void emitirSom() {
        System.out.println("Vrum Vrum.");  
    }

}
