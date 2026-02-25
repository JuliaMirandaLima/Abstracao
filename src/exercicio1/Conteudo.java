package exercicio1;

import java.util.ArrayList;
import java.util.List;

public class Conteudo {
    private String titulo;
    private String tipo;
    private String diretor;
    private List<Pessoa> elenco;

    public Conteudo(String titulo, String tipo, String diretor) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.diretor = diretor;
        this.elenco = new ArrayList<>();
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDiretor() {
        return diretor;
    }
    
    public List<Pessoa> getElenco() {
        return elenco;
    }
    
    public void adicionarAoElenco(Pessoa ator) {
        this.elenco.add(ator);
    }
}