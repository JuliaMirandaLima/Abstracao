package exercicio1;
public class Filme {
    private Elenco elencoAtores;
    private Pessoa diretor;
    private String titulo;

    public Filme(String titulo, Pessoa diretor){
        this.titulo = titulo;
        this.diretor = diretor;
        this.elencoAtores = new Elenco();

    }
    public Elenco getElencoAtores() {
        return elencoAtores;
    }
    public void setElencoAtores(Elenco elencoAtores) {
        this.elencoAtores = elencoAtores;
    }
    public Pessoa getDiretor() {
        return diretor;
    }
    public void setDiretor(Pessoa diretor) {
        this.diretor = diretor;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    
}
