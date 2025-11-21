package modelo.entidade;

import modelo.servico.Relatorio;

public class Curso implements Relatorio {

	private String nome;
	private Integer codigo;
	private Double cargaHoraria;

	public Curso(String nome, Integer codigo, Double cargaHoraria) {
		this.nome = nome;
		this.codigo = codigo;
		this.cargaHoraria = cargaHoraria;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public Double getCargaHoraria() {
		return cargaHoraria;
	}

	public void setCargaHoraria(Double cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}
	
	public void detalharCurso() {
		System.out.println("-------------------------------------");
		System.out.println("INFORMAÇÃO CURSO ");
		System.out.println("Código: " + this.getCodigo());
		System.out.println("Nome : " + this.getNome());
		System.out.println("Carga horária: " + this.getCargaHoraria() + " h");
	}

	@Override
	public String gerarRelatorio() {

		StringBuilder relatorio = new StringBuilder();

		relatorio.append("--- Relatório de Curso ---\n");
		relatorio.append("Nome do Curso: ").append(this.getNome()).append("\n");
		relatorio.append("Código: ").append(this.getCodigo()).append("\n");
		relatorio.append("Carga Horária: ").append(this.getCargaHoraria()).append(" horas\n");
		relatorio.append("----------------------------\n");

		return relatorio.toString();
	}

}
