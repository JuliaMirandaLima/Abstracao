package exercicio3;

import java.util.LinkedList;

public class Cliente {
    private String nome;
    private String email;
    private LinkedList<Pedido> pedidos;// o pedido so vai existir se tiver alguem que fez ele
    public Cliente() {
        this.pedidos = new LinkedList<Pedido>();
    }

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.pedidos = new LinkedList<Pedido>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LinkedList<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(LinkedList<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    // cria dentro - composicao
    public void criarPedido(String data) {
        Pedido pedido = new Pedido(data);
        pedidos.add(pedido);
    }

    //adiciona em um pedido especifico, se o cliente deixa de existir ele tbm deixa
    public void adicionarProdutoAoPedido(int indicePedido, Produto produto) {
        if (indicePedido >= 0 && indicePedido < pedidos.size()) {
            pedidos.get(indicePedido).adicionarProduto(produto);
        }
    }

    // adiciona informacao, tbm é apagado se o cliente for apagado
    public void adicionarInfoNota(int indicePedido, String info) {
        if (indicePedido >= 0 && indicePedido < pedidos.size()) {
            pedidos.get(indicePedido).adicionarInfoNota(info);
        }
    }
}