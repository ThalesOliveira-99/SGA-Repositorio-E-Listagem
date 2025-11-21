package modelo.entidade;

import modelo.servico.Autenticacao;
import modelo.servico.Relatorio;

public abstract class Usuario  implements Autenticacao, Relatorio{

	//Permite que as classes filhas tenham acesso diretamente aos atributos;
	protected String nome;
	protected String login;
	protected String senha;
	
	public Usuario(String nome, String login, String senha) {
		super();
		this.nome = nome;
		this.login = login;
		this.senha = senha;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}
	
	//Assinatura herdada da interface Autenticaçao
	public abstract String getTipo();
	
	@Override
	//Assinatura herdada da interface Relatorio
	public abstract String gerarRelatorio();
	
	public boolean autenticar(String login, String senha) {
		if (this.getLogin().equals(login) && this.senha.equals(senha)) {
			System.out.println("Login autentico");
			return true;
		} else {
			System.out.println("Login ou senha não autenticadas");
			return false;
		}

	}
	
	
}
