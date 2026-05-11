package controller;

import java.util.ArrayList;
import java.util.Scanner;

import model.Aluno;
import service.AlunoService;

public class AlunoController {

    Scanner entrada = new Scanner(System.in);

    private AlunoService service = new AlunoService();

    public void iniciar() {

        int opcao = -1;

        do {

            System.out.println("===================================");
            System.out.println("SISTEMA DE CADASTRO DE ALUNOS");
            System.out.println("===================================");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Buscar aluno");
            System.out.println("4 - Remover aluno");
            System.out.println("0 - Sair");
            System.out.println("-----------------------------------");
            System.out.print("Escolha uma opcao: ");

            try {

                opcao = entrada.nextInt();
                entrada.nextLine();

                switch (opcao) {

                    case 1:

                        cadastrarAluno();
                        break;

                    case 2:

                        listarAluno();
                        break;

                    case 3:

                        buscarAluno();
                        break;

                    case 4:

                        removerAluno();
                        break;

                    case 0:

                        System.out.println("Saindo do sistema...");
                        break;

                    default:

                        System.out.println("Opcao invalida.");
                        break;

                }

            } catch (Exception e) {

                System.out.println("Digite apenas numeros.");

                entrada.nextLine();

            }

            System.out.println();

        } while (opcao != 0);

    }

    public void cadastrarAluno() {

        String nome = "";
        int idade = 0;
        String turma = "";

        boolean continuar = true;

        while (continuar) {

            try {

                System.out.print("Digite o nome do aluno: ");
                nome = entrada.nextLine();

                System.out.print("Digite a idade: ");
                idade = entrada.nextInt();
                entrada.nextLine();

                System.out.print("Digite a turma: ");
                turma = entrada.nextLine();

                service.cadastrarAluno(nome, idade, turma);

                System.out.println("Aluno cadastrado com sucesso.");

                continuar = false;

            } catch (Exception e) {

                System.out.println("Erro ao cadastrar aluno.");

                entrada.nextLine();

            }

        }

    }

    public void listarAluno() {

        ArrayList<Aluno> lista = service.mostrarAlunos();

        if (lista.size() == 0) {

            System.out.println("Nenhum aluno cadastrado.");

        } else {

            for (int i = 0; i < lista.size(); i++) {

                System.out.println("---------------------");
                System.out.println("Aluno " + (i + 1));

                System.out.println("Nome: " + lista.get(i).getNome());
                System.out.println("Idade: " + lista.get(i).getIdade());
                System.out.println("Turma: " + lista.get(i).getTurma());

            }

        }

    }

    public void buscarAluno() {

        String nomeBusca = "";

        System.out.print("Digite o nome do aluno: ");

        nomeBusca = entrada.nextLine();

        Aluno aluno = service.buscarAlunoNome(nomeBusca);

        if (aluno == null) {

            System.out.println("Aluno nao encontrado.");

        } else {

            System.out.println("---------------------");
            System.out.println("Aluno encontrado");
            System.out.println("Nome: " + aluno.getNome());
            System.out.println("Idade: " + aluno.getIdade());
            System.out.println("Turma: " + aluno.getTurma());

        }

    }

    public void removerAluno() {

        String nome = "";

        System.out.print("Digite o nome do aluno para remover: ");

        nome = entrada.nextLine();

        boolean removeu = service.deletarAluno(nome);

        if (removeu == true) {

            System.out.println("Aluno removido.");

        } else {

            System.out.println("Aluno nao encontrado.");

        }

    }

}
