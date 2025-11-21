package modelo.repositorio;

import java.util.ArrayList;
import java.util.List;

import modelo.entidade.Aluno;
import modelo.entidade.Professor;
import modelo.entidade.Usuario;

public class UsuarioRepositorio {

	private List<Usuario> usuarioCadastrados;

	public UsuarioRepositorio() {
		this.usuarioCadastrados = new ArrayList<>();
	}

	public List<Usuario> getUsuarioCadastrados() {
		return usuarioCadastrados;
	}

	public void cadastrarUsuario(Usuario usuario) {
		this.usuarioCadastrados.add(usuario);
	}

	//Encontra um usuário na lista baseado no seu login
	public Usuario findByLogin(String login) {
		for (Usuario usuario : this.usuarioCadastrados) {
			if (usuario.getLogin().equals(login)){
				return usuario;
			}
		}
		return null;
	}
	
	//Método para listar Alunos e Professores
	public List<Usuario> findAll() {
		return this.usuarioCadastrados;
	}
	
	public List<Professor> findAllProfessores() {
		List <Professor> professores = new ArrayList<>();
		
		for(Usuario usuario : this.usuarioCadastrados) {
			//Se for um Professor, fará um "cast" e adicionará
			//instanceof -> vai checar o tipo
			if (usuario instanceof Professor) {
				professores.add((Professor) usuario);
			}
			
		}
		return professores;
	}
	
	public List<Aluno> findAllAlunos() {
		List <Aluno> alunos = new ArrayList<>();
		for(Usuario usuario : this.usuarioCadastrados) {
			if (usuario instanceof Aluno) {
				alunos.add((Aluno) usuario);
			}
		}
		return alunos;
	}

}
