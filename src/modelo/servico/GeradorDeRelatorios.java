package modelo.servico;

import java.util.List;

public class GeradorDeRelatorios {
	
	//<? extends Relatório> -> ele aceita uma lista qualquer tipo(?), desde o Relatorio esteja implementado
	public void imprimirRelatoriosEmLote(List<? extends Relatorio> listaDeEntidades) {

		System.out.println("### INICIANDO GERAÇÃO DE RELATÓRIOS PROFESSORES E ALUNOS ###\n");

		if (listaDeEntidades == null || listaDeEntidades.isEmpty()) {
			System.out.println("Nenhum item encontrado para gerar relatório.");
			System.out.println("### FIM DA GERAÇÃO DE RELATÓRIOS ###\n");
			return;
		}

		// O loop não se importa com o tipo (Aluno, Curso, etc.)
		// Ele só se importa que o 'item' assinou o contrato 'Relatorio'
		for (Relatorio item : listaDeEntidades) {

			// O Java chama o método gerarRelatorio()
			// correto para cada objeto (o do Aluno, ou o do Curso, etc.)
			String relatorioFormatado = item.gerarRelatorio();

			// Imprime o resultado
			System.out.println(relatorioFormatado);
		}

		System.out.println("### FIM DA GERAÇÃO DE RELATÓRIOS ###\n");
	}

}