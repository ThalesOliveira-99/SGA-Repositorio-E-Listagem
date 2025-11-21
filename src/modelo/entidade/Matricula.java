package modelo.entidade;

import java.util.ArrayList;
import java.util.List;

public class Matricula {

	private Aluno aluno;
	private Curso curso;

	// 2. A lista de avaliações (notas) desse aluno NESSA turma
	private List<Avaliacao> avaliacoes;

	public Matricula(Aluno aluno) {
		if (aluno == null) {
			// Não permitir matrícula sem aluno
			throw new IllegalArgumentException("O Aluno não pode ser nulo para criar uma matrícula.");
		}
		this.aluno = aluno;

		// Importante: Sempre inicie a lista no construtor!
		this.avaliacoes = new ArrayList<>();
	}
	
	public Aluno getAluno() {
		return aluno;
	}

	public List<Avaliacao> getAvaliacoes() {
		return avaliacoes;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	/**
	 * Adiciona uma nova avaliação (com nota) para este aluno.
	 */
	public void adicionarAvaliacao(Avaliacao avaliacao) {
		if (avaliacao != null) {
			this.avaliacoes.add(avaliacao);
			System.out.println("-------------------------------------");
			System.out.println(
					"Avaliação :" + avaliacao.getDescricao() + "' adicionada para o aluno " + this.aluno.getNome());
		}
	}

	/**
	 * Método útil que calcula a média final do aluno com base em todas as suas
	 * avaliações nesta matrícula.
	 */
	public double calcularMedia() {
		if (avaliacoes.isEmpty()) {
			return 0.0; // Se não há avaliações, a média é 0
		}

		double somaDasNotas = 0.0;
		int totalDeAvaliacoesComNota = 0;

		for (Avaliacao av : avaliacoes) {
			// Garante que uma avaliação sem nota não quebre o cálculo
			if (av.getNota() != null) {
				somaDasNotas += av.getNota();
				totalDeAvaliacoesComNota++;
			}
		}

		// Evita divisão por zero se houver avaliações sem nota
		if (totalDeAvaliacoesComNota == 0) {
			return 0.0;
		}

		return somaDasNotas / totalDeAvaliacoesComNota;
	}


	
}