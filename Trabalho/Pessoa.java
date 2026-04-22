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

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public Data getNascimento() { return nascimento; }
    public void setNascimento(Data nascimento) { this.nascimento = nascimento; }

    @Override
    public String toString() {
        return "Nome: " + nome +
               "\nTelefone: " + telefone +
               "\nNascimento: " + nascimento;
    }

//Alterações de teste
// Segunda alteração de teste.

}