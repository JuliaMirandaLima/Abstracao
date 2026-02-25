package exercicio1;

import java.util.ArrayList;

public class Usuario {
    private String email;
    private ArrayList<Perfil> perfis; 

     public Usuario(String email){
        this.email = email;
        this.perfis= new ArrayList<>();
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    public ArrayList<Perfil> getPerfis() {
        return perfis;
    }
    public void setPerfis(ArrayList<Perfil> perfis) {
        this.perfis = perfis;
    }

    public void adicionarPefil(Perfil perfil){
        perfis.add(perfil);
        

    }
    
   





}
