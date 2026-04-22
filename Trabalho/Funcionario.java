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

    public String getRegistro() { return registro; }
    public void setRegistro(String registro) { this.registro = registro; }

    public final double getSalario() { return salario; }
    public void setSalario(double salario) {
        // salario é final, setter mantido por compatibilidade mas não altera o valor
    }

    public double bonificar() {
        return salario * 0.10;
    }

    public double getSalarioComBonificacao() {
        return salario + bonificar();
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nRegistro: " + registro +
               String.format("\nSalário: R$ %.2f", salario) +
               String.format("\nSalário com Bonificação: R$ %.2f", getSalarioComBonificacao());
    }
}