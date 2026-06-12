public class cliente {
    private int cpf;
    private String nome;
    private String email;

    public cliente(int cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCpf() {
        return cpf;
    }

    public void setCpf(int cpf) {
        this.cpf = cpf;
    }
    @Override
    public String toString() {
        return "ID: " + cpf + " | Nome: " + nome + " | E-mail: " + email;
    }
}
