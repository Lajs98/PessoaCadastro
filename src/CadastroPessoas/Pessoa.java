package CadastroPessoas;

public class Pessoa {
    private String nome;
    private String endereco;
    private String email;
    private Integer idade;
    private String telefone;

    public Pessoa(String nome, String endereco, String email, Integer idade, String telefone) {
        this.nome = nome;
        this.endereco = endereco;
        this.email = email;
        this.idade = idade;
        this.telefone = telefone;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Endereço: " + endereco);
        System.out.println("Email: " + email);
        System.out.println("Idade: " + idade);
        System.out.println("Telefone: " + telefone);
    }
}
