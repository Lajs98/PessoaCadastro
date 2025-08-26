package CadastroPessoas;

public class PessoaFisica extends Pessoa {
    private String cpf;
    private String rg;
    private String sexo; // M/F/Outro
    private String dataNascimento;

    public PessoaFisica(String nome, String endereco, String email, Integer idade, String telefone,
                        String cpf, String rg, String sexo, String dataNascimento) {
        super(nome, endereco, email, idade, telefone);
        this.cpf = cpf;
        this.rg = rg;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getRg() { return rg; }
    public void setRg(String rg) { this.rg = rg; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("CPF: " + cpf);
        System.out.println("RG: " + rg);
        System.out.println("Sexo: " + sexo);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}
