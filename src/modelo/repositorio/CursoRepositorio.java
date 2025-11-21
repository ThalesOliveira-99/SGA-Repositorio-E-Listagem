package modelo.repositorio;

import java.util.ArrayList;
import java.util.List;

import modelo.entidade.Curso;

public class CursoRepositorio {

	private List<Curso> cursoCadastrados;
	
	public CursoRepositorio() {
		this.cursoCadastrados = new ArrayList<>();
	}

	public List<Curso> getCursoCadastrados() {
		return cursoCadastrados;
	}
	 
	public void setCursoCadastrados(List<Curso> cursoCadastrados) {
		this.cursoCadastrados = cursoCadastrados;
	}
	
	//Adiciona o curso na lista
	public void cadastrarCurso(Curso curso) {
		this.cursoCadastrados.add(curso);
	}
	
	//Método para encontrar o curso pelo código 
	public Curso findByCurso(int codigo) {
		for(Curso x : this.cursoCadastrados) {
			if(x.getCodigo() == codigo) {
				return x;
			}
		}
		return null;
	}
	
	//Método para listar os cursos
	public List<Curso> findAll() {
		return this.cursoCadastrados;
	}
}
