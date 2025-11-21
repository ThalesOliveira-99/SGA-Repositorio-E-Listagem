package modelo.ui;

import java.util.List;
import java.util.Scanner;

import modelo.entidade.Aluno;
import modelo.entidade.Avaliacao;
import modelo.entidade.Matricula;
import modelo.entidade.Turma;
import modelo.entidade.Usuario;
import modelo.servico.SistemaAcademico;

public class MenuUI {

	private SistemaAcademico sistema;

	private Scanner sc;

	public MenuUI(SistemaAcademico sistema) {
		this.sistema = sistema;
		this.sc = new Scanner(System.in);
	}

	/**
	 * Método principal que inicia e exibe o menu deslogado. Este é o ponto de
	 * entrada da UI.
	 */
	public void iniciar() {
		boolean rodando = true;
		while (rodando) {
			limparTela();

			System.out.println("\n--- BEM-VINDO AO SISTEMA EDUCACIONAL ---");
			System.out.println("(Sistema Deslogado)");
			System.out.println("1. Fazer Login");
			System.out.println("0. Sair do Sistema");
			System.out.print("Escolha uma opção: ");

			String opcao = sc.nextLine();

			switch (opcao) {
			case "1":
				fazerLoginUI(); // Chama a tela de login
				break;
			case "0":
				rodando = false; // Encerra o loop
				break;
			default:
				System.out.println("Opção inválida!");
				pressionarEnterParaContinuar(); // Pausa
				break;
			}
		}
		System.out.println("\nEncerrando o sistema. Até logo!");
		sc.close(); // Fecha o Scanner aqui, no fim de tudo
	}

	/**
	 * Cuida da "Tela de Login" e ROTEIA para o menu correto.
	 */
	private void fazerLoginUI() {
		limparTela();
		System.out.println("\n--- Tela de Login ---");
		System.out.print("Digite o login: ");
		String login = sc.nextLine();
		System.out.print("Digite a senha: ");
		String senha = sc.nextLine();

		// Chama o "cérebro" (Serviço) para processar
		Usuario usuarioLogado = this.sistema.fazerLogin(login, senha);

		if (usuarioLogado != null) {
			// SUCESSO! Chama o roteador de menus
			exibirMenuLogado(usuarioLogado);
		} else {
			// Falha no login (o 'sistema' já imprimiu o erro)
			System.out.println("-> Falha no login. Verifique seus dados.");
			pressionarEnterParaContinuar();
		}
	}

	/**
	 * ROTEADOR DE MENUS Decide qual menu exibir com base no tipo de usuário
	 */
	private void exibirMenuLogado(Usuario usuario) {

		if (usuario.getTipo().equals("Administrador")) {
			exibirMenuAdmin(usuario);
		} else if (usuario.getTipo().equals("Professor")) {
			exibirMenuProfessor(usuario);
		} else if (usuario.getTipo().equals("Aluno")) {
			exibirMenuAluno(usuario);
		} else {
			System.out.println("Tipo de usuário desconhecido. Deslogando.");
		}
	}

	// --- 3. MENUS DE PERFIL (ADMIN, PROFESSOR, ALUNO) ---

	/**
	 * Exibe o menu de Administrador (Cadastro e Gerenciamento).
	 */
	private void exibirMenuAdmin(Usuario admin) {
		boolean logado = true;
		while (logado) {
			limparTela();
			System.out.println("\n--- (PAINEL ADMIN: " + admin.getNome() + ") ---");
			System.out.println("1. Cadastrar Novo Aluno");
			System.out.println("2. Cadastrar Novo Professor");
			System.out.println("3. Cadastrar Novo Curso");
			System.out.println("4. Criar Nova Turma");
			System.out.println("5. Matricular Aluno em Turma");
			System.out.println("--- Relatórios ---");
			System.out.println("6. Relatório de Cursos/Usuários (Geral)");
			System.out.println("7. Relatório de Usuários (Separado)");
			System.out.println("0. Deslogar");
			System.out.print("Escolha uma opção: ");
			String opcao = sc.nextLine();

			switch (opcao) {
			case "1":
				cadastrarAlunoUI();
				break;
			case "2":
				cadastrarProfessorUI();
				break;
			case "3":
				cadastrarCursoUI();
				break;
			case "4":
				criarTurmaUI();
				break;
			case "5":
				matricularAlunoUI();
				break;
			case "6":
				gerarRelatoriosGeraisUI();
				break;
			case "7":
				gerarRelatorioUsuariosSeparadosUI();
				break;
			case "0":
				logado = false;
				break;
			default:
				System.out.println("Opção inválida!");
				break;
			}
			if (logado)
				pressionarEnterParaContinuar();
		}
		System.out.println("Deslogando do painel Admin...");
	}

	/**
	 * Exibe o menu de Professor (Lançar Notas).
	 */
	private void exibirMenuProfessor(Usuario professor) {
		boolean logado = true;
		while (logado) {
			limparTela();
			System.out.println("\n--- (PAINEL PROFESSOR: " + professor.getNome() + ") ---");
			System.out.println("1. Lançar Nota para Aluno");
			System.out.println("0. Deslogar");
			System.out.print("Escolha uma opção: ");
			String opcao = sc.nextLine();

			switch (opcao) {
			case "1":
				registrarAvaliacaoUI();
				break;
			case "0":
				logado = false;
				break;
			default:
				System.out.println("Opção inválida!");
				break;
			}
			if (logado)
				pressionarEnterParaContinuar();
		}
		System.out.println("Deslogando do painel Professor...");
	}

	/*
	 * Método para cadastrar Professores
	 */
	private void cadastrarProfessorUI() {
		limparTela();
		System.out.println("\n--- Cadastro de Novo Professor ---");
		System.out.print("Nome completo: ");
		String nome = sc.nextLine();
		System.out.print("Login: ");
		String login = sc.nextLine();
		System.out.print("Senha: ");
		String senha = sc.nextLine();
		System.out.print("Especialidade: ");
		String especialidade = sc.nextLine();

		// Chama o Serviço
		sistema.cadastrarProfessor(nome, login, senha, especialidade);
	}

	/**
	 * Exibe o menu de Aluno (Ver Notas).
	 */
	private void exibirMenuAluno(Usuario aluno) {
		boolean logado = true;
		while (logado) {
			limparTela();
			System.out.println("\n--- (PAINEL ALUNO: " + aluno.getNome() + ") ---");
			System.out.println("1. Ver Minhas Notas/Média");
			System.out.println("0. Deslogar");
			System.out.print("Escolha uma opção: ");
			String opcao = sc.nextLine();

			switch (opcao) {
			case "1":
				verMinhasNotasUI(aluno);
				break;
			case "0":
				logado = false;
				break;
			default:
				System.out.println("Opção inválida!");
				break;
			}
			if (logado)
				pressionarEnterParaContinuar();
		}
		System.out.println("Deslogando do painel Aluno...");
	}

	
		private void verMinhasNotasUI(Usuario aluno) {
			limparTela();
			System.out.println("--- Minhas Turmas e Notas ---");

			// 1. Pede ao sistema lista de turmas do aluno
			List<Turma> minhasTurmas = sistema.getTurmasDoAluno(aluno.getLogin());

			if (minhasTurmas.isEmpty()) {
				System.out.println("Você ainda não está matriculado em nenhuma turma.");
				return; // Retorna ao menu do aluno
			}

			// 2. Lista as turmas em que o aluno está
			System.out.println("Você está matriculado em:");
			for (Turma turma : minhasTurmas) {
				System.out.println("- Código: " + turma.getCodigo() + 
	                               " (Curso: " + turma.getCurso().getNome() + ")");
			}

			// 3. Pergunta ao aluno qual turma ele quer ver
			System.out.print("\nDigite o Código da Turma que deseja ver as notas: ");
			try {
				int codigoTurma = Integer.parseInt(sc.nextLine());


				// 4. Encontrar o objeto Turma que o usuário selecionou
				Turma turmaSelecionada = null;
				for (Turma t : minhasTurmas) {
					// (Usamos '==' pois ambos são 'int' ou 'Integer')
					if (t.getCodigo().equals(codigoTurma)) { 
						turmaSelecionada = t;
						break;
					}
				}

				// 5. Verificar se a turma foi encontrada
				if (turmaSelecionada == null) {
					System.out.println("Erro: Você não está matriculado nesta turma ou o código está errado.");
					return;
				}

				// 6. Pegar os dados da Matrícula (usando a 'turmaSelecionada')
				Matricula dados = turmaSelecionada.getMatriculaDoAluno((Aluno) aluno);
				
				if (dados == null) {
					 // Isso não deveria acontecer se o getTurmasDoAluno funcionou, 
	                 // mas é uma boa verificação de segurança.
					 System.out.println("Erro: Não foi possível encontrar seus dados de matrícula nesta turma.");
					 return;
				}
				
				// 7. Exibe o Relatório de Notas
				System.out.println("\n--- BOLETIM DA TURMA " + codigoTurma + " ---");
				System.out.println("Aluno: " + dados.getAluno().getNome());
				
				//  Pega o curso da 'turmaSelecionada',
				System.out.println("Curso: " + turmaSelecionada.getCurso().getNome()); 

				System.out.println("\n--- Avaliações Lançadas ---");

				if (dados.getAvaliacoes().isEmpty()) {
					System.out.println("(Nenhuma nota lançada nesta turma ainda)");
				} else {
					for (Avaliacao av : dados.getAvaliacoes()) {
						
						System.out.printf("- %-20s: %.2f\n", av.getDescricao(), av.getNota());
					}
				}

				System.out.println("---------------------------------");
				// 8. Exibe a Média (calculada pela Matrícula)
				System.out.printf("MÉDIA FINAL ATUAL: %.2f\n", dados.calcularMedia());
				System.out.println("---------------------------------");

			} catch (NumberFormatException e) {
				System.out.println("Erro: O código da turma deve ser um número.");
			} catch (Exception e) {
				// Captura qualquer outro erro inesperado (como o NullPointer)
	            System.out.println("Erro inesperado: " + e.getMessage());
				e.printStackTrace(); // Ajuda a debugar
	        }
		}

	/*
	 * Método para cadastrar os alunos
	 */
	private void cadastrarAlunoUI() {
		limparTela();
		try {
			System.out.println("\n--- Cadastro de Novo Aluno ---");
			System.out.print("Nome completo: ");
			String nome = sc.nextLine();
			System.out.print("Login (ex: joao.silva): ");
			String login = sc.nextLine();
			System.out.print("Senha: ");
			String senha = sc.nextLine();
			System.out.print("Matrícula (número): ");
			int matricula = Integer.parseInt(sc.nextLine());
			System.out.print("Nome do Curso: ");
			String curso = sc.nextLine();

			// Chama o Serviço
			sistema.cadastrarAluno(nome, login, senha, matricula, curso);

		} catch (NumberFormatException e) {
			System.out.println("Erro: A matrícula deve ser um número.");
		} catch (Exception e) {
			System.out.println("Erro inesperado: " + e.getMessage());
		}
	}

	private void cadastrarCursoUI() {
		limparTela();
		try {
			System.out.println("\n--- Cadastro de Novo Curso ---");
			System.out.print("Nome do Curso: ");
			String nome = sc.nextLine();
			System.out.print("Código (número): ");
			int codigo = Integer.parseInt(sc.nextLine());
			System.out.print("Carga Horária (ex: 3600.0): ");
			double carga = Double.parseDouble(sc.nextLine());

			// Chama o Serviço
			sistema.cadastrarCurso(nome, codigo, carga);
		} catch (NumberFormatException e) {
			System.out.println("Erro: Código e Carga Horária devem ser números.");
		}
	}

	private void criarTurmaUI() {
		limparTela();
		try {
			System.out.println("\n--- Criação de Nova Turma ---");
			System.out.print("Código da Turma (número): ");
			int codigoTurma = Integer.parseInt(sc.nextLine());
			System.out.print("Login do Professor: ");
			String loginProf = sc.nextLine();
			System.out.print("Código do Curso (número): ");
			int codigoCurso = Integer.parseInt(sc.nextLine());

			// Chama o Serviço
			sistema.criarTurma(codigoTurma, loginProf, codigoCurso);
		} catch (NumberFormatException e) {
			System.out.println("Erro: Códigos devem ser números.");
		}
	}

	private void matricularAlunoUI() {
		limparTela();
		try {
			System.out.println("\n--- Matricular Aluno em Turma ---");
			System.out.print("Login do Aluno: ");
			String loginAluno = sc.nextLine();
			System.out.print("Código da Turma: ");
			int codigoTurma = Integer.parseInt(sc.nextLine());

			// Chama o Serviço
			sistema.matricularAlunoEmTurma(loginAluno, codigoTurma);
		} catch (NumberFormatException e) {
			System.out.println("Erro: Código da turma deve ser um número.");
		}
	}

	private void registrarAvaliacaoUI() {
		limparTela();
		try {
			System.out.println("\n--- Lançar Nota (Menu Professor) ---");
			System.out.print("Código da Turma: ");
			int codigoTurma = Integer.parseInt(sc.nextLine());
			System.out.print("Login do Aluno: ");
			String loginAluno = sc.nextLine();
			System.out.print("Descrição (ex: Prova 1): ");
			String desc = sc.nextLine();
			System.out.print("Nota (0.0 a 10.0): ");
			double nota = Double.parseDouble(sc.nextLine());

			// 1. Chama o Serviço para registrar a nota
			boolean sucesso = sistema.registrarAvaliacao(codigoTurma, loginAluno, desc, nota);

			// 2. Se deu certo, busca e exibe a nova média
			if (sucesso) {
				Double novaMedia = sistema.getMediaAlunoEmTurma(loginAluno, codigoTurma);

				if (novaMedia != null) {
					System.out.println("\n=======================================");
					// Formata a média para 2 casas decimais
					System.out.printf("SUCESSO! Nova média do aluno %s: %.2f\n", loginAluno, novaMedia);
					System.out.println("=======================================");
				}
			}
			// (Se 'sucesso' for false, o 'sistema' já imprimiu o erro)

		} catch (NumberFormatException e) {
			System.out.println("Erro: Código e Nota devem ser números.");
		} catch (Exception e) {
			System.out.println("Erro inesperado: " + e.getMessage());
		}
	}

	private void gerarRelatoriosGeraisUI() {
		limparTela();
		System.out.println("\n--- Relatórios Gerais do Sistema (Cursos e Usuários) ---");
		sistema.gerarRelatoriosGerais();
	}

	private void gerarRelatorioUsuariosSeparadosUI() {
		limparTela();
		// O método de UI só precisa chamar o "cérebro" (o serviço)
		sistema.gerarRelatorioDeUsuariosSeparados();
	}

	// --- 5. MÉTODOS UTILITÁRIOS (Limpar Tela / Pausar) ---

	/**
	 * Limpa a tela do console (funciona na maioria dos IDEs/Terminais modernos).
	 */
	private void limparTela() {
		try {
			// Tenta a solução moderna (ANSI)
			System.out.print("\033[H\033[2J");
			System.out.flush();
		} catch (Exception e) {
			// Se falhar, usa a "gambiarra" de pular linhas.
			for (int i = 0; i < 40; ++i) {
				System.out.println();
			}
		}
	}

	/**
	 * Pausa a execução e espera o usuário pressionar [ENTER].
	 */
	private void pressionarEnterParaContinuar() {
		System.out.println("\nPressione [ENTER] para continuar...");
		try {
			sc.nextLine(); // Apenas lê a próxima linha (o Enter)
		} catch (Exception e) {
			// Ignora qualquer erro
		}
	}
}