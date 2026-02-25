package exercicio1;

import java.util.LinkedList;

public class Perfil {
    private String nome;
    private LinkedList<Filme> historico;

    public Perfil() {
    }
    public Perfil(String nome) {
        this.nome = nome;

    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LinkedList<Filme> getHistorico() {
        return historico;
    }
    public void setHistorico(LinkedList<Filme> historico) {
        this.historico = historico;
    }
    public void assitirFilme(Filme filme){
        if (historico == null) {
        historico = new LinkedList<Filme>();
    }
    historico.add(filme);
}
    }
    

   



