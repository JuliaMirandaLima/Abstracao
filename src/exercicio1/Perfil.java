package exercicio1;

import java.util.ArrayList;

public class Perfil {
    private String nome;
    private ArrayList<Conteudo> historico;

    public Perfil(String nome){
        this.nome = nome;
        this.historico = new ArrayList<>();

    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public ArrayList<Conteudo> getHistorico() {
        return historico;
    }
    public void setHistorico(ArrayList<Conteudo> historico) {
        this.historico = historico;
    }

    public void addConteudo(Conteudo conteudo){
        historico.add(conteudo);

    }
    





}
