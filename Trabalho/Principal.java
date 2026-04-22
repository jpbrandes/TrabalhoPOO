public class Principal {
    public static void main(String[] args) {

        // =============================================
        // 1. Vetor de Alunos
        // =============================================
        Aluno[] alunos = new Aluno[3];

        alunos[0] = new Aluno("Ana Silva", "99999-1111", new Data(10, 3, 2002), "RA001");
        alunos[1] = new Aluno("Bruno Costa", "99999-2222", new Data(5, 7, 2001), "RA002");
        alunos[2] = new Aluno("Carla Souza", "99999-3333", new Data(20, 11, 2003), "RA003");

        alunos[0].matricular(5);
        alunos[1].matricular(4);
        alunos[2].matricular(6);

        System.out.println("========== ALUNOS ==========");
        for (Aluno a : alunos) {
            System.out.println(a);
            System.out.printf("Carga horária semanal: %.1f horas%n", a.getCargaSemanal());
            System.out.println("----------------------------");
        }

        // =============================================
        // 2. Funcionário, Chefe e Professor
        // =============================================
        Funcionario func = new Funcionario(
            "Marcos Lima", "88888-0001",
            new Data(15, 6, 1985), "REG001", 3000.00
        );

        Chefe chefe = new Chefe(
            "Fernanda Rocha", "88888-0002",
            new Data(22, 9, 1978), "REG002", 6000.00, "Diretora de RH"
        );

        Professor prof = new Professor(
            "Ricardo Alves", "88888-0003",
            new Data(8, 1, 1980), "REG003", 4000.00, 20
        );

        System.out.println("\n========== FUNCIONÁRIOS ==========");

        System.out.println("\n--- Funcionário ---");
        System.out.println(func.getNome());
        System.out.printf("Salário sem bonificação: R$ %.2f%n", func.getSalario());
        System.out.printf("Salário com bonificação: R$ %.2f%n", func.getSalarioComBonificacao());

        System.out.println("\n--- Chefe ---");
        System.out.println(chefe.getNome() + " (" + chefe.getCargo() + ")");
        System.out.printf("Salário sem bonificação: R$ %.2f%n", chefe.getSalario());
        System.out.printf("Salário com bonificação: R$ %.2f%n", chefe.getSalarioComBonificacao());

        System.out.println("\n--- Professor ---");
        System.out.println(prof.getNome() + " | Horas-aula: " + prof.getHorasAula());
        System.out.printf("Salário sem bonificação: R$ %.2f%n", prof.getSalario());
        System.out.printf("Salário com bonificação: R$ %.2f%n", prof.getSalarioComBonificacao());
    }
}