package exercicico4;

public class Motorista {
    private String nome;
    private String placaCarro;
    private String modeloCarro;
    private HistoricoCorridas historicoCorridas;
    
    public Motorista() {
        this.historicoCorridas = new HistoricoCorridas();
    }
    
    public Motorista(String nome, String placaCarro, String modeloCarro) {
        this.nome = nome;
        this.placaCarro = placaCarro;
        this.modeloCarro = modeloCarro;
        this.historicoCorridas = new HistoricoCorridas();
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getPlacaCarro() {
        return placaCarro;
    }
    
    public void setPlacaCarro(String placaCarro) {
        this.placaCarro = placaCarro;
    }
    
    public String getModeloCarro() {
        return modeloCarro;
    }
    
    public void setModeloCarro(String modeloCarro) {
        this.modeloCarro = modeloCarro;
    }
    
    public HistoricoCorridas getHistoricoCorridas() {
        return historicoCorridas;
    }
    
    public void setHistoricoCorridas(HistoricoCorridas historicoCorridas) {
        this.historicoCorridas = historicoCorridas;
    }
    
    public void aceitarCorrida(Corrida corrida) {
        corrida.setMotorista(this);
        this.historicoCorridas.addCorrida(corrida);
        corrida.getPassageiro().getHistoricoCorridas().addCorrida(corrida);
    }
}