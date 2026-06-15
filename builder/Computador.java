package builder;

public class Computador {
    private String processador;
    private String ram;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public Computador(String processador, String ram, String armazenamento, String placaDeVideo, String sistemaOperacional) {
        this.processador = processador;
        this.ram = ram;
        this.armazenamento = armazenamento;
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public String toString() {
        return "Processador: " + (processador != null ? processador : "N/A") + "\n" +
               "RAM: " + (ram != null ? ram : "N/A") + "\n" +
               "Armazenamento: " + (armazenamento != null ? armazenamento : "N/A") + "\n" +
               "Placa de vídeo: " + (placaDeVideo != null ? placaDeVideo : "N/A") + "\n" +
               "Sistema operacional: " + (sistemaOperacional != null ? sistemaOperacional : "N/A");
    }
}
