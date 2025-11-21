package modelo.repositorio;

import java.util.ArrayList;
import java.util.List;

import modelo.entidade.Aluno;
import modelo.entidade.Matricula;
import modelo.entidade.Turma;

public class TurmaRepositorio {

	private List<Turma> turmas;

	public TurmaRepositorio() {
		this.turmas = new ArrayList<>();
	}

	public List<Turma> getTurmas() {
		return turmas;
	}

	public void setTurmas(List<Turma> turmas) {
		this.turmas = turmas;
	}

	// Método para adicionar Turma
	public void cadastrarTurma(Turma turma) {
		this.turmas.add(turma);
	}

	// Encontrar turma
	public Turma findByTurma(int codigo) {
		for (Turma x : this.turmas) {
			if (x.getCodigo() == codigo) {
				return x;
			}
		}
		return null;
	}

	// Listar todas as turmas
	public List<Turma> findAll() {
		return this.turmas;
	}
	
	/*
	 * Encontra todas as turmas em que o aluno estiver matriculado
	 */
	public List<Turma> findByAluno(Aluno aluno) {
		List<Turma> turmasDoAluno = new ArrayList<>();
		
		//1. Percorre todas as turmas cadastradas
		for(Turma x : this.turmas) {
			
			//2. Pega a lista de matrículas de cada turma
			// Verifica o nome do getter de matrícula na classe Turma
			for (Matricula matriculas : x.getMatriculas()) {
				//3. Se o aluno estiver na lista, adicionará a Turma	
				if(matriculas.getAluno().equals(aluno)) {
					turmasDoAluno.add(x);
					break;//Para de procurar nesta turma e vai para a próxima
				}
			}
		}
		return turmasDoAluno;
	}
}
