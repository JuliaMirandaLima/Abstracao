package exercicio2;

import java.util.ArrayList;
import java.util.List;

// Classe Hospital (opcional - para gerenciar médicos e pacientes)
public class Hospital {
    private String nome;
    private List<Medico> medicos;
    private List<Paciente> pacientes;
    
    public Hospital(String nome) {
        this.nome = nome;
        this.medicos = new ArrayList<>();
        this.pacientes = new ArrayList<>();
    }
    
    public void adicionarMedico(Medico medico) {
        medicos.add(medico);
    }
    
    public void adicionarPaciente(Paciente paciente) {
        pacientes.add(paciente);
    }
    
    public List<Medico> getMedicos() {
        return medicos;
    }
    
    public List<Paciente> getPacientes() {
        return pacientes;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMedicos(List<Medico> medicos) {
        this.medicos = medicos;
    }

    public void setPacientes(List<Paciente> pacientes) {
        this.pacientes = pacientes;
    }
}