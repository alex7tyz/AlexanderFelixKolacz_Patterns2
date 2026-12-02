package Builder;

public class Computador {
    private String processador;
    private String ram;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public Computador(String processador, String ram, String armazenamento,
                      String placaDeVideo, String sistemaOperacional) {
        this.processador = processador;
        this.ram = ram;
        this.armazenamento = armazenamento;
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }
    public void exibir() {
        System.out.println("Processador: " + processador);
        System.out.println("RAM: " + ram);
        System.out.println("Armazenamento: " + armazenamento);
        System.out.println("Placa de vídeo: " + placaDeVideo);
        System.out.println("Sistema operacional: " + sistemaOperacional);
    }
}