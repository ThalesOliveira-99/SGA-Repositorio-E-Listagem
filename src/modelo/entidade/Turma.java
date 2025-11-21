package modelo.entidade;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Turma {

	private Integer codigo;
	private Professor professor;
	private Curso curso;

	// Em vez de saber quais alunos tem, vai saber quantas matriculas tem
	private List<Matricula> matriculas;

	public Turma(Integer codigo, Professor professor, Curso curso) {
		this.codigo = codigo;
		this.professor = professor;
		this.curso = curso;
		this.matriculas = new ArrayList<Matricula>();
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public Professor getProfessor() {
		return professor;
	}

	public void setProfessor(Professor professor) {
		this.professor = professor;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public List<Matricula> getAvaliacao() {
		return matriculas;
	}

	public List<Matricula> getMatriculas() {
		return matriculas;
	}

	public void setMatriculas(List<Matricula> matriculas) {
		this.matriculas = matriculas;
	}

	public void matricularAluno(Aluno aluno) {
		// 1. Verifica se o aluno já está na lista de matrículas
		for (Matricula matriculasExistente : this.matriculas) {
			if (matriculasExistente.getAluno().equals(aluno)) {
				System.out.println("-------------------------------------");
				System.out.println("Erro: Aluno " + aluno.getNome() + " já está matriculasdo nesta turma.");
				return;
			}
		}

		// 2. Se não estiver, cria uma nova matrícula e a adiciona na lista
		Matricula novamatriculas = new Matricula(aluno);
		this.matriculas.add(novamatriculas);
		System.out.println("-------------------------------------");
		System.out.println("Aluno " + aluno.getNome() + " matriculado com sucesso na turma " + this.codigo);
	}

	/**
	 * Lança uma avaliação (com nota) para um aluno específico desta turma.
	 */
	public void lancarNota(Aluno aluno, Avaliacao avaliacao) {
		// 1. Procura a matrícula referente àquele aluno
		for (Matricula matriculas : this.matriculas) {
			if (matriculas.getAluno().equals(aluno)) {

				// 2. Se encontrar, adiciona a avaliação na lista DELE
				matriculas.adicionarAvaliacao(avaliacao);
				return;
			}
		}

		// 3. Se o loop terminar, o aluno não foi encontrado nesta turma
		System.out.println("-------------------------------------");
		System.out.println("Erro: Aluno " + aluno.getNome() + " não foi encontrado nesta turma para lançar nota.");
	}

	public Double getMediaDoAluno(Aluno aluno) {

		// (Verifique o nome da sua lista de matrículas,
		// pode ser 'matriculas' ou 'listaDeMatriculas')
		for (Matricula matricula : this.matriculas) {

			if (matricula.getAluno().equals(aluno)) {
				// Encontrou! Pede para a Matrícula (que já sabe) calcular
				return matricula.calcularMedia();
			}
		}

		// Se o loop terminar, o aluno não foi encontrado nesta turma
		return null;
	}

	public void mostrarResumoTurma() {
		System.out.println("-------------------------------------");
		System.out.println("Resumo da Turma: " + this.getCodigo());
		System.out.println("Curso: " + this.curso.getNome());
		System.out.println("Professor: " + this.professor.getNome());
		System.out.println("Quantidade de Alunos: " + this.matriculas.size());
		System.out.println("-------------------------------------");

		System.out.println("Alunos e Médias:");
		if (this.matriculas.isEmpty()) {
			System.out.println("Nenhum aluno matriculasdo.");
		} else {
			for (Matricula matriculas : this.matriculas) {
				System.out.println(
						"- Aluno: " + matriculas.getAluno().getNome() + " (Média: " + matriculas.calcularMedia() + ")");
			}
		}
	}

	public boolean removerAluno(Aluno alunoParaRemover) {

		if (alunoParaRemover == null) {
			System.out.println("Erro: Aluno inválido (nulo).");
			return false;
		}

		// 2. Para remover um item de uma lista enquanto percorremos ela,
		// devemos usar um 'Iterator'.
		Iterator<Matricula> iterador = this.matriculas.iterator();

		while (iterador.hasNext()) { // Enquanto houver uma próxima matrícula na lista...
			Matricula matriculasAtual = iterador.next(); // Pega a matrícula

			// 3. Verifica se o aluno desta matrícula é o que queremos remover
			if (matriculasAtual.getAluno().equals(alunoParaRemover)) {

				// 4. Encontrou! Remove a matrícula da lista usando o iterador.
				iterador.remove();
				System.out.println("-------------------------------------");
				System.out.println("Aluno " + alunoParaRemover.getNome() + " foi removido com sucesso da turma.");
				return true; // Sucesso, pode parar o método
			}
		}

		// 5. Se o 'while' terminar, é porque não encontrou o aluno
		System.out.println("-------------------------------------");
		System.out.println("Erro: Aluno " + alunoParaRemover.getNome() + " não foi encontrado nesta turma.");
		return false;
	}

	public Matricula getMatriculaDoAluno(Aluno aluno) {
		// (Verifique o nome da sua lista de matrículas)
		for (Matricula matricula : this.matriculas) {
			if (matricula.getAluno().equals(aluno)) {
				return matricula; // Encontrou! Retorna o objeto inteiro.
			}
		}
		return null; // Não encontrou o aluno nesta turma
	}

}
