public class Professor extends Funcionario {
    private int horasAula;

    public Professor(String nome, String telefone, Data nascimento, String registro, double salario, int horasAula) {
        super(nome, telefone, nascimento, registro, salario);
        this.horasAula = horasAula;
    }

    public Professor(String nome, Data nascimento, String registro, double salario, int horasAula) {
        super(nome, nascimento, registro, salario);
        this.horasAula = horasAula;
    }

    public int getHorasAula() { return this.horasAula; }
    public void setHorasAula(int horasAula) { this.horasAula = horasAula; }

    @Override
    public double bonificar() {
        return this.horasAula * 10.0;
    }

    @Override
    public double getSalarioComBonificacao() {
        return getSalario() + bonificar();
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nHoras-aula semanais: " + getHorasAula();
    }
}