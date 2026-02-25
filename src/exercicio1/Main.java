package exercicio1;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("amanda@gmail.com");
        String perfil1 = ("julia");
        String perfil2 = ("marcia");
        String perfil3 = ("larissa");
        usuario.adicionarPefil(perfil1);
        // criando atores e filme
        Ator antagnista =new Ator("Fulano, ", "ingles", "ação") ;
        Ator protagonista = new Ator("Fulana 2", "ingles", "açaõ");

        Filme filme1= new Filme();
        filme1.setTitulo("Filmão");
        filme1.getElenco().addAtorNoElenco(protagonista);
        filme1.getElenco().addAtorNoElenco(antagnista);
        filme1.setElenco(null);

        System.out.println("Usuario: " + usuario.getEmail());
        for (Perfil p : usuario.getPerfis()) {
            System.out.println(usuario.getPerfis(p));
            
        }









        
}
}