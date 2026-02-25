package exercicico4;

public class Corrida {
    private String origem;
    private String destino;
    private double valor;
    private Passageiro passageiro;
    private Motorista motorista;
    private Pagamento pagamento;
    
    public Corrida(String origem, String destino, double valor, Passageiro passageiro, Motorista motorista) {
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
        this.passageiro = passageiro;
        this.motorista = motorista;
        // Composição: Pagamento é criado junto com a Corrida
        this.pagamento = new Pagamento(this);
    }
    
    public String getOrigem() {
        return origem;
    }
    
    public void setOrigem(String origem) {
        this.origem = origem;
    }
    
    public String getDestino() {
        return destino;
    }
    
    public void setDestino(String destino) {
        this.destino = destino;
    }
    
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        this.valor = valor;
        if (pagamento != null) {
            pagamento.setValor(valor);
        }
    }
    
    public Passageiro getPassageiro() {
        return passageiro;
    }
    
    public void setPassageiro(Passageiro passageiro) {
        this.passageiro = passageiro;
    }
    
    public Motorista getMotorista() {
        return motorista;
    }
    
    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }
    
    public Pagamento getPagamento() {
        return pagamento;
    }
    
    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
    
    @Override
    public String toString() {
        return "Corrida [origem=" + origem + ", destino=" + destino + 
               ", valor=R$" + String.format("%.2f", valor) + 
               ", passageiro=" + passageiro.getNome() + 
               ", motorista=" + motorista.getNome() + "]";
    }
}