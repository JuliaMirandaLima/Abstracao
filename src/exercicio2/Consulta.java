package exercicio2;

// Classe Consulta
public class Consulta {
    private String data;
    private String hora;
    private Medico medico;
    private Paciente paciente;
    private Prontuario prontuario; // Prontuário só existe associado a uma consulta
    
    public Consulta(String data, String hora, Medico medico, Paciente paciente) {
        this.data = data;
        this.hora = hora;
        this.medico = medico;
        this.paciente = paciente;
        this.prontuario = null;
    }
    
    public String getData() {
        return data;
    }
    
    public String getHora() {
        return hora;
    }
    
    public Medico getMedico() {
        return medico;
    }
    
    public Paciente getPaciente() {
        return paciente;
    }
    
    public Prontuario getProntuario() {
        return prontuario;
    }
    
    // Método para gerar prontuário para esta consulta
    public void gerarProntuario(String descricao, String diagnostico) {
        this.prontuario = new Prontuario(this.data, descricao, diagnostico);
    }
    
    // Verifica se a consulta já tem prontuário
    public boolean temProntuario() {
        return prontuario != null;
    }
}