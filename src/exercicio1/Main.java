package exercicio1;

public class Main {
    public static void main(String[] args) {
        // Criando usuário e perfis
        Usuario usuario = new Usuario("amanda@gmail.com");
        Perfil perfil1 = new Perfil("Amanda");
        Perfil perfil2 = new Perfil("Mãe da Amanda");
        Perfil perfil3 = new Perfil("perfil irmão amanda");

        usuario.adicionarPefil(perfil1);
        usuario.adicionarPefil(perfil2);
        usuario.adicionarPefil(perfil3);

        System.out.println("Os perfis do usuário " + usuario.getEmail() + " :");
        for (Perfil p : usuario.getPerfis()) {
            System.out.println(p.getNome());
        }
        System.out.println();

        // Criando filme 1
        Pessoa diretor = new Pessoa("Alan");
        Filme filme = new Filme("Interestelar", diretor);

        Pessoa ator1 = new Pessoa("fulano");
        Pessoa ator2 = new Pessoa("fulano2");
        Pessoa ator3 = new Pessoa("fulano3");

        filme.getElencoAtores().adicionarAtores(ator1);
        filme.getElencoAtores().adicionarAtores(ator2);
        filme.getElencoAtores().adicionarAtores(ator3);

        // Criando filme 2
        Pessoa diretor2 = new Pessoa("Christopher Nolan");
        Filme filme2 = new Filme("Oppenheimer", diretor2);

        Pessoa ator4 = new Pessoa("Cillian Murphy");
        Pessoa ator5 = new Pessoa("Emily Blunt");
        Pessoa ator6 = new Pessoa("Robert Downey Jr.");

        filme2.getElencoAtores().adicionarAtores(ator4);
        filme2.getElencoAtores().adicionarAtores(ator5);
        filme2.getElencoAtores().adicionarAtores(ator6);

        // Criando conteúdos
        Conteudo conteudo1 = new Conteudo(filme.getTitulo(), "filme", diretor.getNome());
        Conteudo conteudo2 = new Conteudo(filme2.getTitulo(), "filme", diretor2.getNome());
        
        // Adicionando elenco do filme1 ao conteudo1
        for (Pessoa ator : filme.getElencoAtores().getAtores()) {
            conteudo1.adicionarAoElenco(ator);
        }
        
        // Adicionando elenco do filme2 ao conteudo2
        for (Pessoa ator : filme2.getElencoAtores().getAtores()) {
            conteudo2.adicionarAoElenco(ator);
        }

        // Adicionando conteúdos ao histórico dos perfis
        perfil1.addConteudo(conteudo1);  
        perfil2.addConteudo(conteudo2); 
        perfil1.addConteudo(conteudo2);
        System.out.println("Conteúdos assistidos pelo perfil " + perfil1.getNome() + " :");
        System.out.println("----------------------------------------");

        for (Conteudo c : perfil1.getHistorico()) {
            System.out.println("Titulo: " + c.getTitulo());
            System.out.println("Tipo: " + c.getTipo());
            System.out.println("Diretor: " + c.getDiretor());
            System.out.println("Elenco do filme: ");

           
            for (Pessoa ator : c.getElenco()) {
                System.out.println("  - " + ator.getNome());
            }

            System.out.println();
        }
        
        System.out.println("Conteúdos assistidos pelo perfil " + perfil2.getNome() + " :");
        System.out.println("----------------------------------------");
        
        for (Conteudo c : perfil2.getHistorico()) {
            System.out.println("Titulo: " + c.getTitulo());
            System.out.println("Tipo: " + c.getTipo());
            System.out.println("Diretor: " + c.getDiretor());
            System.out.println("Elenco do filme: ");

            for (Pessoa ator : c.getElenco()) {
                System.out.println("  - " + ator.getNome());
            }

            System.out.println();
        }
    }
}