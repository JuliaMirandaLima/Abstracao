package exercicio3;

import java.util.LinkedList;

public class NotaFiscal {
    private LinkedList<String> informacoes;

    public NotaFiscal() {
        this.informacoes = new LinkedList<String>();
    }

    public LinkedList<String> getInformacoes() {
        return informacoes;
    }

    public void setInformacoes(LinkedList<String> informacoes) {
        this.informacoes = informacoes;
    }

    public void adicionarInfo(String info) {
        informacoes.add(info);
    }
}