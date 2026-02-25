package exercicico4;

public class Passageiro {
    private String nome;
    private String telefone;
    private HistoricoCorridas historicoCorridas;
    
    public Passageiro() {
        this.historicoCorridas = new HistoricoCorridas();
    }
    
    public Passageiro(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
        this.historicoCorridas = new HistoricoCorridas();
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public HistoricoCorridas getHistoricoCorridas() {
        return historicoCorridas;
    }
    
    public void setHistoricoCorridas(HistoricoCorridas historicoCorridas) {
        this.historicoCorridas = historicoCorridas;
    }
    
    public void solicitarCorrida(Motorista motorista, String origem, String destino, double valor) {
        Corrida corrida = new Corrida(origem, destino, valor, this, motorista);
        motorista.getHistoricoCorridas().addCorrida(corrida);
        this.historicoCorridas.addCorrida(corrida);
    }
}