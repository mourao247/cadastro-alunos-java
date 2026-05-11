package service;

import java.util.ArrayList;

import model.Aluno;
import repository.AlunoRepository;

public class AlunoService {

    private AlunoRepository repository = new AlunoRepository();

    public void cadastrarAluno(String nome, int idade, String turma) {

        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setIdade(idade);
        aluno.setTurma(turma);

        repository.salvarAluno(aluno);

    }

    public ArrayList<Aluno> mostrarAlunos() {

        ArrayList<Aluno> lista = repository.listarAlunos();

        return lista;

    }

    public Aluno buscarAlunoNome(String nome) {

        Aluno aluno = repository.procurarAluno(nome);

        if (aluno != null) {

            return aluno;

        }

        return null;

    }

    public boolean deletarAluno(String nome) {

        boolean apagou = repository.excluirAluno(nome);

        if (apagou) {

            return true;

        }

        return false;

    }

}
