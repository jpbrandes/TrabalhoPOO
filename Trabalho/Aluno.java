public class Aluno extends Pessoa {
    private String ra;
    private int disciplinas;
    private boolean matricula;

    public Aluno(String nome, String telefone, Data nascimento, String ra) {
        super(nome, telefone, nascimento);
        this.ra = ra;
        this.matricula = false;
    }

    public Aluno(String nome, Data nascimento, String ra) {
        super(nome, nascimento);
        this.ra = ra;
        this.matricula = false;
    }

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }

    public int getDisciplinas() { return disciplinas; }
    public void setDisciplinas(int disciplinas) { this.disciplinas = disciplinas; }

    public void matricular(int disciplinas) {
        this.matricula = true;
        this.disciplinas = disciplinas;
    }

    public double getCargaSemanal() {
        return disciplinas * 4.0;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nRA: " + ra +
               "\nDisciplinas: " + disciplinas +
               "\nMatriculado: " + (matricula ? "Sim" : "Não") +
               "\nCarga Semanal: " + getCargaSemanal() + "h";
    }
}