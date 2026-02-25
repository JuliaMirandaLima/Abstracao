package exercicio1;

public class Main {
    // No main, corrija assim:
    public static void main(String[] args) {
        Usuario usuario = new Usuario("amanda@gmail.com");
        String perfil1 = "julia"; // remova os parênteses desnecessários
        String perfil2 = "marcia";
        String perfil3 = "larissa";

        usuario.adicionarPefil(perfil1);
        usuario.adicionarPefil(perfil2);
        usuario.adicionarPefil(perfil3);

        // Criando atores e filme
        Ator antagonista = new Ator("Fulano", "ingles", "ação");
        Ator protagonista = new Ator("Fulana 2", "ingles", "ação");
        Ator protagonista2 = new Ator("Fulaninha", "ingles", "comedia");

        Filme filme1 = new Filme();
        filme1.setTitulo("Filmão");
        Elenco elenco = new Elenco();
        filme1.setElenco(elenco);

        // Addd atores
        filme1.getElenco().addAtorNoElenco(protagonista);
        filme1.getElenco().addAtorNoElenco(antagonista);

        Filme filme2 = new Filme();
        filme2.setTitulo("Filmasso");
        filme2.setElenco(elenco);

        filme1.setTitulo("Filmão");
        Elenco elenco1 = new Elenco();
        elenco1.addAtorNoElenco(protagonista);
        elenco1.addAtorNoElenco(antagonista);
        filme1.setElenco(elenco1);

        filme2.setTitulo("Filmasso");
        Elenco elenco2 = new Elenco();
        elenco2.addAtorNoElenco(protagonista);
        elenco2.addAtorNoElenco(protagonista2);
        filme2.setElenco(elenco2);

        Perfil perfilJulia = usuario.getPerfis().get(0);
        perfilJulia.assitirFilme(filme1);
        perfilJulia.assitirFilme(filme2);

        Perfil perfilMarcia = usuario.getPerfis().get(1);
        perfilMarcia.assitirFilme(filme2);

        System.out.println("----------------------------------");
        System.out.println("Usuario: " + usuario.getEmail());
        System.out.println("----------------------------------");
        System.out.println("Perfis do usuário");
        for (Perfil p : usuario.getPerfis()) {
            System.out.println(p.getNome());
        }

        System.out.println("-------------------------------");
        System.out.println("Histórico da Julia:");
        if (perfilJulia.getHistorico() != null) {
            for (Filme f : perfilJulia.getHistorico()) {
                System.out.println("Filme assistido: " + f.getTitulo());
                System.out.println("Elenco do filme:");

                Elenco elencoJulia = f.getElenco();
                if (elencoJulia != null) {
                    for (Ator a : elencoJulia.getAtores()) {
                        System.out.println(a.getNome() + " - " + a.getIdiomaNativo() + " - " + a.getEspecialidade());

                    }

                } else {
                    System.out.println("houve um erro ao imrimir o elenco");
                }
            }
        }

    }
}