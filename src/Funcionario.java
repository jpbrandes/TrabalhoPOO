public class Funcionario extends Pessoa {
    private String registro;
    private final double salario;

    public Funcionario(String nome, String telefone, Data nascimento, String registro, double salario) {
        super(nome, telefone, nascimento);
        this.registro = registro;
        this.salario = salario;
    }

    public Funcionario(String nome, Data nascimento, String registro, double salario) {
        super(nome, nascimento);
        this.registro = registro;
        this.salario = salario;
    }

    public String getRegistro() { return this.registro; }
    public void setRegistro(String registro) { this.registro = registro; }

    public final double getSalario() { return this.salario; }
    public void setSalario(double salario) {
    }

    public double bonificar() {
        return this.salario * 0.10;
    }

    public double getSalarioComBonificacao() {
        return this.salario + bonificar();
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nRegistro: " + getRegistro() +
               String.format("\nSalário: R$ %.2f", getSalario()) +
               String.format("\nSalário com Bonificação: R$ %.2f", getSalarioComBonificacao());
    }
}