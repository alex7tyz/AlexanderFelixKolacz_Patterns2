package Builder;

public class ComputadorBuilder {
    private String processador;
    private String ram;
    private String armazenamento;
    private String placaDeVideo = "N/A";
    private String sistemaOperacional = "N/A";
    public ComputadorBuilder processador(String processador) {
        this.processador = processador;
        return this;
    }
    public ComputadorBuilder ram(String ram) {
        this.ram = ram;
        return this;
    }
    public ComputadorBuilder armazenamento(String armazenamento) {
        this.armazenamento = armazenamento;
        return this;
    }
    public ComputadorBuilder placaDeVideo(String placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
        return this;
    }
    public ComputadorBuilder sistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
        return this;
    }
    public Computador build() {
        return new Computador(processador, ram, armazenamento, placaDeVideo, sistemaOperacional);
    }
}