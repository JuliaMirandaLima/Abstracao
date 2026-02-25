package exercicio2;

public class Main {
    public static void main(String[] args) {
        // Criando hospital (composicao - hospital existe)
        Hospital hospital = new Hospital("Hospital Sao Lucas");

        // Criando medicos (podem existir sem hospital - agregacao)
        Medico drJoao = new Medico("Dr. Joao", "Cardiologista");
        Medico drMaria = new Medico("Dra. Maria", "Pediatra");
        
        // agreacao
        hospital.adicionarMedico(drJoao);
        hospital.adicionarMedico(drMaria);

        //composicao
        hospital.criarPaciente("Carlos");
        hospital.criarPaciente("Ana");

        //pegar pra imprimir o prontuario e a consulta e ele rs
        Paciente pacienteCarlos = hospital.getPacientes().get(0);
        Paciente pacienteAna = hospital.getPacientes().get(1);

        //esqueleto da consula - 2 pro carlos e 1 pra ana
        Consulta consulta1 = new Consulta("25/02/2026", drJoao);
        consulta1.adicionarInfoProntuario("Paciente com pressao alta");
        consulta1.adicionarInfoProntuario("Receitado remedio X");
        pacienteCarlos.adicionarConsulta(consulta1);

        Consulta consulta2 = new Consulta("26/02/2026", drMaria);
        consulta2.adicionarInfoProntuario("Paciente com febre");
        consulta2.adicionarInfoProntuario("Recomendado repouso");
        pacienteCarlos.adicionarConsulta(consulta2);

        
        Consulta consulta3 = new Consulta("25/02/2026", drMaria);
        consulta3.adicionarInfoProntuario("Paciente com alergia");
        consulta3.adicionarInfoProntuario("Receitado antialergico");
        pacienteAna.adicionarConsulta(consulta3);

        // listando consulta de cada um

        //Ana
        System.out.println("----------------------------------");
        System.out.println("Paciente Ana");
        System.out.println("----------------------------------");
        for (Consulta c : pacienteAna.getConsultas()) {
            System.out.println("Data: " + c.getData());
        }
        // *Mostrar historico de prontuarios
        System.out.println("\n----------------------------------");
        System.out.println("Historico Ana");
        System.out.println("----------------------------------\"");
        for (Consulta c : pacienteAna.getConsultas()) {
            System.out.println("Data: " + c.getData());
            System.out.println("Medico: " + c.getMedico().getNome());
            System.out.println("Especiealidade médica :" + c.getMedico().getEspecialidade());
            System.out.println("Prontuario:");
            for (String info : c.getProntuario().getInformacoes()) {
                System.out.println("  - " + info);
            }
            System.out.println();
        }

        //PEdro
         System.out.println("----------------------------------");
        System.out.println("Paciente Carlos");
        System.out.println("----------------------------------");
        for (Consulta c : pacienteCarlos.getConsultas()) {
            System.out.println("Data: " + c.getData());
        }

        // *Mostrar historico de prontuarios
        System.out.println("\n----------------------------------");
        System.out.println("Historico Carlos");
        System.out.println("----------------------------------\"");
        for (Consulta c : pacienteCarlos.getConsultas()) {
            System.out.println("Data: " + c.getData());
            System.out.println("Medico: " + c.getMedico().getNome());
            System.out.println("Especialidade médica : "+ c.getMedico().getEspecialidade());
            System.out.println("Prontuario:");
            for (String info : c.getProntuario().getInformacoes()) {
                System.out.println("  - " + info);
            }
            System.out.println();
        }
    }
}