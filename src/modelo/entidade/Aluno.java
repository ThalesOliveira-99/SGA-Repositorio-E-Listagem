package modelo.entidade;

import modelo.servico.Autenticacao;
import modelo.servico.Relatorio;

public class Aluno extends Usuario implements Autenticacao, Relatorio {

	private int matricula;
	private String curso;

	public Aluno(String nome, String login, String senha, int matricula, String curso) {
		super(nome, login, senha);
		this.matricula = matricula;
		this.curso = curso;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	@Override
	public boolean autenticar(String login, String senha) {
		if (this.getLogin().equals(login) && this.senha.equals(senha)) {
			System.out.println("Login autentico");
			return true;
		} else {
			System.out.println("Login ou senha não autenticadas");
			return false;
		}

	}

	@Override
	public String getTipo() {
		return "Aluno";
	}

	@Override
	public String gerarRelatorio() {

		//StringBuilder para montar a String de forma eficiente
		StringBuilder relatorio = new StringBuilder();

		relatorio.append("--- Relatório de Aluno ---\n");
		relatorio.append("Tipo: ").append(this.getTipo()).append("\n");
		relatorio.append("Nome: ").append(this.getNome()).append("\n"); // getNome() herdado
		relatorio.append("Matrícula: ").append(this.getMatricula()).append("\n");
		relatorio.append("Curso: ").append(this.getCurso()).append("\n");
		relatorio.append("Login: ").append(this.getLogin()).append("\n"); // getLogin() herdado
		relatorio.append("----------------------------\n");
		
		return relatorio.toString();
	}

}
