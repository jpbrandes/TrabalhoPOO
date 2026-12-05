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

    public String getRa() { return this.ra; }
    public void setRa(String ra) { this.ra = ra; }

    public int getDisciplinas() { return this.disciplinas; }
    public void setDisciplinas(int disciplinas) { this.disciplinas = disciplinas; }

    public void matricular(int disciplinas) {
        this.matricula = true;
        this.disciplinas = disciplinas;
    }

    public double getCargaSemanal() {
        return this.disciplinas * 4.0;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nRA: " + getRa() +
               "\nDisciplinas: " + getDisciplinas() +
               "\nMatriculado: " + (this.matricula ? "Sim" : "Não") +
               "\nCarga Semanal: " + getCargaSemanal() + "h";
    }
}