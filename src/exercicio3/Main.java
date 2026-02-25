package exercicio3;

public class Main {
    public static void main(String[] args) {
        // fornecedres
        Fornecedor fornecedor1 = new Fornecedor("Fornecedor A", "12.345.678/0001-90");
        Fornecedor fornecedor2 = new Fornecedor("Fornecedor B", "98.765.432/0001-10");

        // produtos agregando fornecedores
        Produto produto1 = new Produto("Notebook", 3500.00, fornecedor1);
        Produto produto2 = new Produto("Mouse", 50.00, fornecedor1);
        Produto produto3 = new Produto("Teclado", 120.00, fornecedor2);
        Produto produto4 = new Produto("Monitor", 800.00, fornecedor2);

        // cliente
        Cliente cliente = new Cliente("Joao Silva", "joao@email.com");
        //composicao
        cliente.criarPedido("25/02/2026");
        cliente.criarPedido("26/02/2026");

        // add pedidos
        cliente.adicionarProdutoAoPedido(0, produto1);
        cliente.adicionarProdutoAoPedido(0, produto2);
        cliente.adicionarProdutoAoPedido(1, produto3);
        cliente.adicionarProdutoAoPedido(1, produto4);

        // add informacoes na nota
        cliente.adicionarInfoNota(0, "Pagamento aprovado");
        cliente.adicionarInfoNota(0, "Entrega prevista: 28/02/2026");
        cliente.adicionarInfoNota(1, "Pagamento pendente");
        cliente.adicionarInfoNota(1, "Aguardando confirmacao");

        // mostrar pedidos
        System.out.println("------------------------------------");
        System.out.println("Pedidos do cliente: " + cliente.getNome());
        System.out.println("------------------------------------");
        for (Pedido p : cliente.getPedidos()) {
            System.out.println("Data: " + p.getData());
            System.out.println("Nota Fiscal: " + p.getNotaFiscal().getInformacoes());
        }

        // pedidos
        System.out.println("\n---------------------------------");
        System.out.println("Pedido:");
        System.out.println("-----------------------------------");
        Pedido primeiroPedido = cliente.getPedidos().get(0);
        for (Produto p : primeiroPedido.getProdutos()) {
            System.out.println("Produto: " + p.getNome());
            System.out.println("Preco: R$" + p.getPreco());
        }

        // *Exibir fornecedor de um produto
        System.out.println("\n=================================");
        System.out.println("FORNECEDOR DO NOTEBOOK");
        System.out.println("=================================");
        System.out.println("Produto: " + produto1.getNome());
        System.out.println("Fornecedor: " + produto1.getFornecedor().getNome());
        System.out.println("CNPJ: " + produto1.getFornecedor().getCnpj());

        // Mostrando notas fiscais completas
        System.out.println("\n=================================");
        System.out.println("NOTAS FISCAIS");
        System.out.println("=================================");
        for (Pedido p : cliente.getPedidos()) {
            System.out.println("Pedido - Data: " + p.getData());
            System.out.println("Nota Fiscal: " + p.getNotaFiscal().getInformacoes()); // CORRIGIDO
            System.out.println("Informacoes:");
            for (String info : p.getNotaFiscal().getInformacoes()) {
                System.out.println("  - " + info);
            }
            System.out.println();
        }
    }
}