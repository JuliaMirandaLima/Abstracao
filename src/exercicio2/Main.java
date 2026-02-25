package exercicio2;

public class Main {
    public static void main(String[] args) {
        Hospital hospita = new Hospital("Hospital São Lucas");
        

        //criando médicos
        Medico medico1 = new Medico("Dr. João Silva", "123.456.789-00", "CRM-12345", "Cardiologista");
        Medico medico2 = new Medico("Dra. Maria Santos", "987.654.321-00", "CRM-54321", "Pediatra");

        hospita.adicionarMedico(medico1);
        hospita.adicionarMedico(medico2);

        //criando pacientes 
        Paciente paciente1 = new Paciente("Joao Almeida", "111.111.111-00");
        Paciente paciente2 = new Paciente("Milena Cruz", "222.222.222-99");
         Paciente paciente3 = new Paciente("Julia Miranda Lima" , "122.333.222.33");

         hospita.adicionarPaciente(paciente1);
         hospita.adicionarPaciente(paciente2);
         hospita.adicionarPaciente(paciente3);

        Consulta consulta1 = new Consulta("12/02/2025", "13:00", medico1, paciente1);
        Consulta consulta2 = new Consulta("12/02/2025", "13:00", medico2, paciente2);
        Consulta consulta3 = new Consulta("13/02/2025", "13:00", medico1, paciente1);

        paciente1.adicionarConsulta(consulta1);
        paciente2.adicionarConsulta(consulta2);
        paciente1.adicionarConsulta(consulta3);

        consulta1.gerarProntuario("vomito e diarreia", "virose");
        consulta2.gerarProntuario("machas no corpo e dor no corpo", "Dengue");
        consulta3.gerarProntuario("manchas no corpo e coceira" , "catapora");

        System.out.println("----------------------------");
        System.out.println( hospita.getNome());
        System.out.println("----------------------------");

        System.out.println("Paciente : " + paciente1.getNome());
        System.out.println("CPF: " + paciente1.getCpf());
        
        for (Consulta c : paciente1.getConsultas()) {
            System.out.println( "-----------------------------------");
            System.out.println("data: " + c.getData());
            System.out.println("hora: " + c.getHora());
            System.out.println("médico : " + c.getMedico().getNome() + "-" + c.getMedico().getEspecialidade());
            System.out.println("identificaçaão médica : "+ c.getMedico().getCrm());
            if(c.temProntuario()){
                System.out.println("Diagnóstico : " + c.getProntuario().getDiagnostico());
                System.out.println("------------------------------------");

            }

            else { 
                System.out.println("Ainda não possiui prontoarios inseridos");
                System.out.println("-------------------------------------------");
            }
            
        }

        System.out.println("Paciente : " + paciente2.getNome());
        System.out.println("CPF: " + paciente2.getCpf());
        
        

        for (Consulta c : paciente2.getConsultas()) {
            System.out.println( "-----------------------------------");
            System.out.println("data: " + c.getData());
            System.out.println("hora: " + c.getHora());
            System.out.println("médico : " + c.getMedico().getNome() + "-" + c.getMedico().getEspecialidade());
            System.out.println("identificaçaão médica : "+ c.getMedico().getCrm());
            if(c.temProntuario()){
                System.out.println("Diagnóstico : " + c.getProntuario().getDiagnostico());
                System.out.println("------------------------------------");

            }

            else { 
                System.out.println("Ainda não possiui prontoarios inseridos");
                System.out.println("-------------------------------------------");
            }
            
        }

        System.out.println("Paciente : " + paciente3.getNome());
        System.out.println("CPF: " + paciente3.getCpf());

        for (Consulta c : paciente3.getConsultas()) {
            System.out.println( "-----------------------------------");
            System.out.println("data: " + c.getData());
            System.out.println("hora: " + c.getHora());
            System.out.println("médico : " + c.getMedico().getNome() + "-" + c.getMedico().getEspecialidade());
            System.out.println("identificaçaão médica : "+ c.getMedico().getCrm());
            if(c.temProntuario()){
                System.out.println("Diagnóstico : " + c.getProntuario().getDiagnostico());
                System.out.println("------------------------------------");

            } else { 
                System.out.println("Ainda não possiui prontoarios inseridos");
                System.out.println("-------------------------------------------");
            }
            
        }
        

    }
    

}
