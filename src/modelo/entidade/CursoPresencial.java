package modelo.entidade;

public class CursoPresencial extends Curso {

	private String salaDeAula;
	
	public CursoPresencial(String nome, int codigo, double cargaHoraria, String salaDeAula) {
		super(nome, codigo, cargaHoraria);
		this.salaDeAula = salaDeAula;
	}
	
	public String getSalaDeAula() {
		return salaDeAula;
	}

	public void setSalaDeAula(String salaDeAula) {
		this.salaDeAula = salaDeAula;
	}

	@Override
	public void detalharCurso() {
		super.detalharCurso();
		System.out.println("Sala: " + this.getSalaDeAula()); 
        System.out.println("-------------------------------------");
	}
	
		
}
