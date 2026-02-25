package exercicio2;

import java.util.LinkedList;

public class Hospital {
    private String nome;
    private LinkedList<Medico> medicos; // AGREGAÇÃO - médicos existem fora
    private LinkedList<Paciente> pacientes; // COMPOSIÇÃO - pacientes são criados aqui

    public Hospital(String nome) {
        this.nome = nome;
        this.medicos = new LinkedList<Medico>();
        this.pacientes = new LinkedList<Paciente>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LinkedList<Medico> getMedicos() {
        return medicos;
    }

    public void setMedicos(LinkedList<Medico> medicos) {
        this.medicos = medicos;
    }

    public LinkedList<Paciente> getPacientes() {
        return pacientes;
    }

    public void setPacientes(LinkedList<Paciente> pacientes) {
        this.pacientes = pacientes;
    }
    // pesquisei tbm, fala que o medico devido ao crm(que eu nao colocquei) é um exemplo de que o medico nao é criado pelo hospital e sim contratado por ele
    public void adicionarMedico(Medico medico) {
        medicos.add(medico);
    }

    // eu nao sei qual era o mais correto, pesquisei e falam que o mais comum é hospitais criarem um paciente ent colocquei ele como composicao
    public void criarPaciente(String nome) {
        Paciente paciente = new Paciente(nome);
        pacientes.add(paciente);
    }
}