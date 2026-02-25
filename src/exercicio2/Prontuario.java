package exercicio2;

// Classe Prontuario
public class Prontuario {
    private String data;
    private String descricao;
    private String diagnostico;
    
    public Prontuario(String data, String descricao, String diagnostico) {
        this.data = data;
        this.descricao = descricao;
        this.diagnostico = diagnostico;
    
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
}