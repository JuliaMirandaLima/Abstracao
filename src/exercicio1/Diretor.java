package exercicio1;

public class Diretor {

    private Pessoa nomeDiretor;
    // pode ser implementado depis sua especiealidade 


    public Diretor(Pessoa nome){
        this.nomeDiretor = nome;

    }
     public Pessoa getNomeDiretor() {
        return nomeDiretor;
    }

    public void setNomeDiretor(Pessoa nomeDiretor) {
        this.nomeDiretor = nomeDiretor;
    }

}
