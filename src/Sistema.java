import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sistema {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<Evento> listaDeEventos = new ArrayList<>();
        List<Usuario> listaDeUsuarios = new ArrayList<>();

        // Loop para cadastrar eventos e usuários
        String opcao = "";
        do {
            System.out.println("O que deseja fazer?");
            System.out.println("1 - Cadastrar novo evento");
            System.out.println("2 - Cadastrar novo usuário");
            System.out.println("3 - Procurar eventos existentes");
            System.out.println("0 - Sair");
            System.out.print("Digite a sua opção: ");
            opcao = leitor.nextLine();

            switch (opcao) {
                case "1":
                    cadastrarEvento(leitor, listaDeEventos);
                    break;
                case "2":
                    cadastrarUsuario(leitor, listaDeUsuarios);
                    break;
                case "3":
                    procurarEventos();
                    break;
                case "0":
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Inválida! Tente novamente.");
            }
        } while (!opcao.equals("0"));

        leitor.close();
    }

    public static void cadastrarEvento(Scanner leitor, List<Evento> listaDeEventos) {
        System.out.println("Cadastro de Novo Evento:");

        System.out.print("Nome do Evento: ");
        String nomeEvento = leitor.nextLine();

        System.out.print("Endereço: ");
        String enderecoEvento = leitor.nextLine();

        System.out.print("Horário: ");
        String horarioEvento = leitor.nextLine();

        System.out.print("Descrição do Evento: ");
        String descricaoEvento = leitor.nextLine();

        Evento novoEvento = new Evento(nomeEvento, enderecoEvento, horarioEvento, descricaoEvento);
        listaDeEventos.add(novoEvento);

        try {
            FileWriter fileWriter = new FileWriter("events.data", true);
            PrintWriter arquivoDoEventos = new PrintWriter(fileWriter);

            arquivoDoEventos.println(novoEvento.paraString());

            arquivoDoEventos.close();
            System.out.println("Evento cadastrado e salvo com sucesso!");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro ao salvar o evento no arquivo.");
            e.printStackTrace();
        }
    }

    public static void procurarEventos() {
        System.out.println("Eventos existentes:");
        try {
            File arquivoDeEventos = new File("events.data");
            Scanner leitorDeArquivo = new Scanner(arquivoDeEventos);

            while (leitorDeArquivo.hasNextLine()) {
                String linha = leitorDeArquivo.nextLine();
                System.out.println(linha);
            }
            leitorDeArquivo.close();
        } catch (Exception e) {
            System.out.println("Ocorreu um erro ao ler o arquivo de eventos.");
            e.printStackTrace();
        }
    }

    public static void cadastrarUsuario(Scanner leitor, List<Usuario> listaDeUsuarios) {
        System.out.println("Cadastro de Novo Usuário:");

        System.out.print("Nome do Usuário: ");
        String nomeUsuario = leitor.nextLine();

        System.out.print("CPF do Usuário: ");
        String cpfUsuario = leitor.nextLine();

        System.out.print("E-mail do Usuário: ");
        String emailUsuario = leitor.nextLine();

        System.out.print("Senha do Usuário: ");
        String senhaUsuario = leitor.nextLine();


        Usuario novoUsuario = new Usuario(nomeUsuario, cpfUsuario, emailUsuario, senhaUsuario);
        listaDeUsuarios.add(novoUsuario);

        try {
            FileWriter fileWriter = new FileWriter("users.data", true);
            PrintWriter arquivoDeUsuarios = new PrintWriter(fileWriter);

            arquivoDeUsuarios.println(novoUsuario.paraString());

            arquivoDeUsuarios.close();
            System.out.println("Usuário cadastrado e salvo com sucesso!");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro ao salvar o usuário no arquivo.");
            e.printStackTrace();
        }
    }
}

class Evento {
    private String nome;
    private String endereco;
    private String horario;
    private String descricao;

    public Evento(String nome, String endereco, String horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.horario = horario;
        this.descricao = descricao;
    }

    public String paraString() {
        return this.nome + ";" + this.endereco + ";" + this.horario + ";" + this.descricao;
    }
}

class Usuario {
    private String nome;
    private String cpf;
    private String email;
    private String senha;

    public Usuario(String nome, String cpf, String email, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
    }

    public String paraString() {
        return this.nome + ";" + this.cpf + ";" + this.email + ";" + this.senha;
    }
}