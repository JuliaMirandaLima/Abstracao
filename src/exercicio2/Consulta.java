package exercicio2;

public class Consulta {
    private String data;
    private Medico medico; // medico vai existir independente
    private Prontuario prontuario; // se a consulta sumir o prontuario some tbm

    public Consulta() {
        // vai garantir ser criado junto da consulta
        this.prontuario = new Prontuario();
    }

    public Consulta(String data, Medico medico) {
        this.data = data;
        this.medico = medico;// recebido por parametro
        this.prontuario = new Prontuario();//criado
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) { 
        this.medico = medico;
    }

    public Prontuario getProntuario() {
        return prontuario;
    }

    public void setProntuario(Prontuario prontuario) {
        this.prontuario = prontuario;
    }

    // aidiciona informacao
    public void adicionarInfoProntuario(String info) {
        prontuario.adicionarInfo(info);
    }
}