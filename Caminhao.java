public class Caminhao extends Veiculo {
    int cargaMaxima;


    public Caminhao(int carga) {
        this.cargaMaxima = carga;
        this.velocidadeAtual = 0;
    }
    public void carregarCarga() {
        System.out.println("Caminhão carregando " + cargaMaxima + "toneladas.");
    }

    @Override
    public void emitirSom() {
        System.out.println("Broooom!");
    } 
}
