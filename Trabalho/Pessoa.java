public class Pessoa {
    private String nome;
    private String telefone;
    private Data nascimento;

    public Pessoa(String nome, String telefone, Data nascimento) {
        this.nome = nome;
        this.telefone = telefone;
        this.nascimento = nascimento;
    }

    public Pessoa(String nome, Data nascimento) {
        this.nome = nome;
        this.nascimento = nascimento;
    }

    public String getNome() { return this.nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return this.telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public Data getNascimento() { return this.nascimento; }
    public void setNascimento(Data nascimento) { this.nascimento = nascimento; }

    @Override
    public String toString() {
        return "Nome: " + getNome() +
               "\nTelefone: " + getTelefone() +
               "\nNascimento: " + getNascimento();
    }

}