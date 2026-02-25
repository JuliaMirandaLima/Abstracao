package exercicico4;

public class Main {
    public static void main(String[] args) {

        // Criando passageiros
        Passageiro passageiro1 = new Passageiro("João", "(11) 99999-8888");
        Passageiro passageiro2 = new Passageiro("Maria", "(11) 97777-6666");

        // Criando motoristas
        Motorista motorista1 = new Motorista("Carloa", "ABC-1234", "Fiat Uno");
        Motorista motorista2 = new Motorista("Ana", "XYZ-5678", "Civic");
        // Passageiro1 solicita corrida com motorista1
        passageiro1.solicitarCorrida(motorista1, "Lago municipal", "Teatro", 25.50);

        // Passageiro2 solicita corrida com motorista2
        passageiro2.solicitarCorrida(motorista2, "Shopping Catuai", "Aeroporto", 85.00);
        // Mais uma corrida
        passageiro1.solicitarCorrida(motorista2, "zoologico", "IFPR", 18.75);
        System.out.println("--------------------------------------------------------");
        // listando corridas do motorista1
        System.out.println("Corridas do motorista " + motorista1.getNome());
        motorista1.getHistoricoCorridas().listarCorridas();

        System.out.println("\nCorridas do motorista " + motorista2.getNome());
        motorista2.getHistoricoCorridas().listarCorridas();

        System.out.println("\n-----------------------------------------------------");

        System.out.println("\nCorridas do passageiro " + passageiro1.getNome());
        passageiro1.getHistoricoCorridas().listarCorridas();

        System.out.println("\nCorridas do passageiro " + passageiro2.getNome());
        passageiro2.getHistoricoCorridas().listarCorridas();

        System.out.println("---------------------------------------"); // so pra separa cada exigencia

        // mostar pagamento de uma corrida
        System.out.println("Pagamento da 1ª corrida do passageiro " + passageiro1.getNome());
        passageiro1.getHistoricoCorridas().mostrarPagamentoCorrida(0);

        
    }
}