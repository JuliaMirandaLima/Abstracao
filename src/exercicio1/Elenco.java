package exercicio1;

import java.util.ArrayList;
import java.util.LinkedList;

public class Elenco {

    private LinkedList<Ator> atores;

     public Elenco() {
        atores = new LinkedList<>();
    }

    public LinkedList<Ator> getAtores() {
        return atores;
    }

    public void setAtores(LinkedList<Ator> atores) {
        this.atores = atores;
    }
    // agregacao
    public void addAtorNoElenco(Ator ator){
        atores.add(ator);

    }

    
    

}
