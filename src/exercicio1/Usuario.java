package exercicio1;

import java.util.ArrayList;
import java.util.LinkedList;

public class Usuario {
    private String email;
    private LinkedList<Perfil> perfis;
     public Usuario(String email){// quem vai ser chamado quando o usuario cria
        this.email = email;
        this.perfis= new LinkedList<Perfil>();
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LinkedList<Perfil> getPerfis() {
        return perfis;
    }
    public void setPerfis(LinkedList<Perfil> perfis) {
        this.perfis = perfis;
    }

    // composicao
    public void adicionarPefil(String nome){
        Perfil perfil = new Perfil(nome);
        perfis.add(perfil);// se em algum momento o usuario deixar de existir tudo nele deixa de existir tmb
        

    }
    
   





}
