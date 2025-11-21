package modelo.entidade;

import modelo.servico.Autenticacao;
import modelo.servico.Relatorio;

public class Professor extends Usuario implements Autenticacao, Relatorio {

	private String especialidade;

	public Professor(String nome, String login, String senha, String especialidade) {
		super(nome, login, senha);
		this.especialidade = especialidade;
	}

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}

	public void infoProfessor() {
		System.out.println("-------------------------------------");
		System.out.println("INFORMAÇÃO PROFESSOR(A)");
		System.out.println("Professor: " + this.getNome());
		System.out.println("Especialidade: " + this.getEspecialidade());
	}

	@Override
	public String getTipo() {
		return "Professor";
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
	public String gerarRelatorio() {

		StringBuilder relatorio = new StringBuilder();

		relatorio.append("--- Relatório de Professor ---\n");
		relatorio.append("Tipo: ").append(this.getTipo()).append("\n");
		relatorio.append("Nome: ").append(this.getNome()).append("\n"); // herdado
		relatorio.append("Especialidade: ").append(this.getEspecialidade()).append("\n");
		relatorio.append("---------------------------------\n");
		
		return relatorio.toString();
	}

}
