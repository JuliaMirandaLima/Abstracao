package exercicio2;

import java.util.ArrayList;
import java.util.List;

// Classe Paciente
public class Paciente {
    private String nome;
    private String cpf;
    private List<Consulta> consultas;
    
    public Paciente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        
        this.consultas = new ArrayList<>();
    }


    public String getNome() {
        return nome;
    }



    public void setNome(String nome) {
        this.nome = nome;
    }



    public String getCpf() {
        return cpf;
    }



    public void setCpf(String cpf) {
        this.cpf = cpf;
    }



    public List<Consulta> getConsultas() {
        return consultas;
    }



    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }

     public void adicionarConsulta(Consulta consulta) {
        this.consultas.add(consulta);
    }

    
    
}