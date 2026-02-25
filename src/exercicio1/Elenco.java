package exercicio1;

import java.util.ArrayList;

public class Elenco {
    private ArrayList<Pessoa> atores; // criei essa classe pq o elenco vai ser composto de varios atores
    // o elenco pode trazer mais coisas como quantos membros tem etc 

    public Elenco(){
        this.atores = new ArrayList<>();

    }

    public ArrayList<Pessoa> getAtores() {
        return atores;
    }

    public void setAtores(ArrayList<Pessoa> atores) {
        this.atores = atores;
    }

    public void adicionarAtores(Pessoa pessoa){
        atores.add(pessoa);

    }
    
    
    

}
