package modelo.entidade;

public class Avaliacao {

	private Double nota;
	private String descricao;

	public Avaliacao(Double nota, String descricao) {
		this.descricao = descricao;
		this.atribuirNota(nota);// Usar o método como validação
	}

	public Avaliacao() {
	}

	public Double getNota() {
		return nota;
	}

	private void setNota(Double nota) {// Deve ser privado para forçar o uso do "atribuirNota"
		this.nota = nota;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public boolean atribuirNota(double valor) {

		// 1. Valida o 'valor' que veio como PARAMÊTRO
		if (valor >= 0.0 && valor <= 10.0) {
			// 2. Se for valido, atribui a nota
			this.setNota(valor);
			System.out.println("-------------------------------------");
			System.out.println(
					"Avaliação " + this.getDescricao() + ", Nota: " + this.getNota() + "!!! Atribuída com Sucesso");
			return true;
		} else {
			// 3. Se o valor for inválido, informa o erro e não atribui
			System.out.println("-------------------------------------");
			System.out.println("Erro!!! A nota " + valor + " está fora do Intervalo entre [0,10]");
			return false;
		}

	}

}
