package CadastroPessoas;

public class PessoaJuridica extends Pessoa {
    private String cnpj;
    private String razaoSocial;
    private String nomeFantasia;
    private String inscricaoEstadual;
    private String areaDeAtuacao;

    public PessoaJuridica(String nome, String endereco, String email, Integer idade, String telefone,
                          String cnpj, String razaoSocial, String nomeFantasia,
                          String inscricaoEstadual, String areaDeAtuacao) {
        super(nome, endereco, email, idade, telefone);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
        this.nomeFantasia = nomeFantasia;
        this.inscricaoEstadual = inscricaoEstadual;
        this.areaDeAtuacao = areaDeAtuacao;
    }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getRazaoSocial() { return razaoSocial; }
    public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }

    public String getNomeFantasia() { return nomeFantasia; }
    public void setNomeFantasia(String nomeFantasia) { this.nomeFantasia = nomeFantasia; }

    public String getInscricaoEstadual() { return inscricaoEstadual; }
    public void setInscricaoEstadual(String inscricaoEstadual) { this.inscricaoEstadual = inscricaoEstadual; }

    public String getAreaDeAtuacao() { return areaDeAtuacao; }
    public void setAreaDeAtuacao(String areaDeAtuacao) { this.areaDeAtuacao = areaDeAtuacao; }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Razão Social: " + razaoSocial);
        System.out.println("Nome Fantasia: " + nomeFantasia);
        System.out.println("Inscrição Estadual: " + inscricaoEstadual);
        System.out.println("Área de Atuação: " + areaDeAtuacao);
    }
}
