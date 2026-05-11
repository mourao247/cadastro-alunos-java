package repository;

import java.util.ArrayList;

import model.Aluno;

public class AlunoRepository {

    private ArrayList<Aluno> alunos = new ArrayList<Aluno>();

    public void salvarAluno(Aluno aluno) {

        alunos.add(aluno);

    }

    public ArrayList<Aluno> listarAlunos() {

        return alunos;

    }

    public Aluno procurarAluno(String nome) {

        Aluno alunoEncontrado = null;

        for (int i = 0; i < alunos.size(); i++) {

            if (alunos.get(i).getNome().equalsIgnoreCase(nome)) {

                alunoEncontrado = alunos.get(i);

            }

        }

        return alunoEncontrado;

    }

    public boolean excluirAluno(String nome) {

        boolean removido = false;

        for (int i = 0; i < alunos.size(); i++) {

            if (alunos.get(i).getNome().equalsIgnoreCase(nome)) {

                alunos.remove(i);

                removido = true;

            }

        }

        return removido;

    }

}
