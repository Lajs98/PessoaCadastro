package CadastroPessoas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Pessoa> pessoas = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n--- SISTEMA DE CADASTRO ---");
            System.out.println("1 - Cadastrar Pessoa Física");
            System.out.println("2 - Cadastrar Pessoa Jurídica");
            System.out.println("3 - Listar Pessoas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- Cadastro Pessoa Física ---");
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("RG: ");
                    String rg = sc.nextLine();

                    System.out.print("Sexo (M/F/Outro): ");
                    String sexo = sc.nextLine();

                    System.out.print("Data de Nascimento (dd/mm/aaaa): ");
                    String dataNasc = sc.nextLine();

                    PessoaFisica pf = new PessoaFisica(
                            nome, endereco, email, idade, telefone,
                            cpf, rg, sexo, dataNasc
                    );

                    pessoas.add(pf);
                    System.out.println("Pessoa Física cadastrada com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- Cadastro Pessoa Jurídica ---");
                    System.out.print("Nome do Responsável: ");
                    String nomePJ = sc.nextLine();

                    System.out.print("Endereço: ");
                    String enderecoPJ = sc.nextLine();

                    System.out.print("Email: ");
                    String emailPJ = sc.nextLine();

                    System.out.print("Idade do Responsável: ");
                    int idadePJ = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefonePJ = sc.nextLine();

                    System.out.print("CNPJ: ");
                    String cnpj = sc.nextLine();

                    System.out.print("Razão Social: ");
                    String razao = sc.nextLine();

                    System.out.print("Nome Fantasia: ");
                    String fantasia = sc.nextLine();

                    System.out.print("Inscrição Estadual: ");
                    String inscricao = sc.nextLine();

                    System.out.print("Área de Atuação: ");
                    String area = sc.nextLine();

                    PessoaJuridica pj = new PessoaJuridica(
                            nomePJ, enderecoPJ, emailPJ, idadePJ, telefonePJ,
                            cnpj, razao, fantasia, inscricao, area
                    );

                    pessoas.add(pj);
                    System.out.println("Pessoa Jurídica cadastrada com sucesso!");
                    break;

                case 3:
                    System.out.println("\n--- Lista de Pessoas Cadastradas ---");
                    if (pessoas.isEmpty()) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                    } else {
                        for (Pessoa p : pessoas) {
                            System.out.println("-------------------------------");
                            p.exibirDados();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 0);

        sc.close();
    }
}
