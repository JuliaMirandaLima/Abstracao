package exercicio2;

import java.util.ArrayList;
import java.util.List;

// Classe Medico
public class Medico {
    private String nome;
    private String cpf;
    private String crm;
    private String especialidade;
    
    public Medico(String nome, String cpf, String crm, String especialidade) {
        this.nome = nome;
        this.cpf = cpf;
        this.crm = crm;
        this.especialidade = especialidade;
    }
    
    public String getNome() {
        return nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public String getCrm() {
        return crm;
    }
    
    public String getEspecialidade() {
        return especialidade;
    }
}