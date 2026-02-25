package exercicio2;

import java.util.LinkedList;

public class Prontuario {
    private LinkedList<String> informacoes;

    public Prontuario() {
        this.informacoes = new LinkedList<String>();
    }

    public LinkedList<String> getInformacoes() {
        return informacoes;
    }

    public void setInformacoes(LinkedList<String> informacoes) {
        this.informacoes = informacoes;
    }

    // adiciona uma informacao ao prontuario
    public void adicionarInfo(String info) {
        informacoes.add(info);
    }
}