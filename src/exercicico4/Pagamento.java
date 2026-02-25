package exercicico4;

public class Pagamento {
    private double valor;
    private Corrida corrida;
    
    public Pagamento(Corrida corrida) {
        this.corrida = corrida;
        this.valor = corrida.getValor();
    }
    
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        this.valor = valor;
    }
    public Corrida getCorrida() {
        return corrida;
    }
    
    public void setCorrida(Corrida corrida) {
        this.corrida = corrida;
    }
   
    
    @Override
    public String toString() {
        return "Pagamento [valor=R$" + String.format("%.2f", valor) +
               ", corrida=" + corrida.getOrigem() + " -> " + corrida.getDestino() + "]";
    }
}