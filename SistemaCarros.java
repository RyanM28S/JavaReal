public class SistemaCarros {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Civic", "Preto");
        System.out.println("Modelo do Carro: " + meuCarro.getModelo());
        System.out.println("Cor do Carro: " + meuCarro.getCor());
        meuCarro.acelerar(60);
        meuCarro.frear(20);
        meuCarro.ligar();
        meuCarro.desligar();
        meuCarro.emitirSom();

        System.out.println("-----------------------------------");

        Caminhao meuCaminhao = new Caminhao(10);
        System.out.println("Carga maxima do caminhão: " + meuCaminhao.cargaMaxima + "toneladas.");
        meuCaminhao .acelerar(40);
        meuCaminhao.frear(15);
        meuCaminhao.carregarCarga();
        meuCaminhao.emitirSom();


    }
}
