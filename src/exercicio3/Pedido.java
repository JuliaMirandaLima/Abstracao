package exercicio3;

import java.util.LinkedList;

public class Pedido {
    private String data;
    private LinkedList<Produto> produtos;//agregacao
    private NotaFiscal notaFiscal;// a nota nao vai existir sem o pedido

    public Pedido() {
        this.produtos = new LinkedList<Produto>();
        this.notaFiscal = new NotaFiscal(); 
    }

    public Pedido(String data) {
        this.data = data;
        this.produtos = new LinkedList<Produto>();
        this.notaFiscal = new NotaFiscal();
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public LinkedList<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(LinkedList<Produto> produtos) {
        this.produtos = produtos;
    }

    public NotaFiscal getNotaFiscal() {
        return notaFiscal;
    }

    public void setNotaFiscal(NotaFiscal notaFiscal) {
        this.notaFiscal = notaFiscal;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }
    public void adicionarInfoNota(String info) {
        notaFiscal.adicionarInfo(info);
    }
}