package exercicico4;
import java.util.LinkedList;

public class HistoricoCorridas {
    private LinkedList<Corrida> corridas;
    
    public HistoricoCorridas() {
        corridas = new LinkedList<>();
    }
    
    public LinkedList<Corrida> getCorridas() {
        return corridas;
    }
    
    public void setCorridas(LinkedList<Corrida> corridas) {
        this.corridas = corridas;
    }
    
    public void addCorrida(Corrida corrida) {
        corridas.add(corrida);
    }
    
    // lista todas as corridas
    public void listarCorridas() {
        if (corridas.isEmpty()) {
            System.out.println("Nenhuma corrida no histórico.");
        } else {
            for (Corrida corrida : corridas) {
                System.out.println(corrida);
            }
        }
    }
    
    // mostrar pagamento de uma corrida específica
    public void mostrarPagamentoCorrida(int indice) {
        if (indice >= 0 && indice < corridas.size()) {
            Corrida corrida = corridas.get(indice);
            System.out.println(corrida.getPagamento());
        } else {
            System.out.println("Índice de corrida inválido!");
        }
    }
}