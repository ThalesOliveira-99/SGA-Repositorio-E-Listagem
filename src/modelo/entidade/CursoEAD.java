package modelo.entidade;

public class CursoEAD extends Curso{
	
	private String plataformaVirtual;

	public CursoEAD(String nome, int codigo, double cargaHoraria, String plataformaVirtual) {
		super(nome, codigo, cargaHoraria);
		this.plataformaVirtual = plataformaVirtual;
	}
	
	public String getPlataformaVirtual() {
		return plataformaVirtual;
	}

	public void setPlataformaVirtual(String plataformaVirtual) {
		this.plataformaVirtual = plataformaVirtual;
	}

	@Override
	public void detalharCurso() {
		super.detalharCurso();
		System.out.println("Plataforma: " + this.plataformaVirtual);
		System.out.println("-------------------------------------");
	}
	
}
