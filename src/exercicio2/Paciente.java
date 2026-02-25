package exercicio2;

import java.util.LinkedList;

public class Paciente {
    private String nome;
    private LinkedList<Consulta> consultas;

    public Paciente() {
        this.consultas = new LinkedList<Consulta>();//criado pra garantir que se aciente sumir a consulta dele tbm some
    }

    public Paciente(String nome) {
        this.nome = nome;
        this.consultas = new LinkedList<Consulta>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LinkedList<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(LinkedList<Consulta> consultas) {
        this.consultas = consultas;
    }

    //agregacao
    public void adicionarConsulta(Consulta consulta) {
        consultas.add(consulta);
    }
}