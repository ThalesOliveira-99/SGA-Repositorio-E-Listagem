package modelo.servico;

import java.util.ArrayList;
import java.util.List;

import modelo.entidade.Aluno;
import modelo.entidade.Avaliacao;
import modelo.entidade.Curso;
import modelo.entidade.Matricula;
import modelo.entidade.Professor;
import modelo.entidade.Turma;
import modelo.entidade.Usuario;
import modelo.repositorio.CursoRepositorio;
import modelo.repositorio.TurmaRepositorio;
import modelo.repositorio.UsuarioRepositorio;

public class SistemaAcademico {

	// 1. Dependências (As "Ferramentas" do Sistema)

	private UsuarioRepositorio usuarioRepositorio;
	private CursoRepositorio cursoRepositorio;
	private TurmaRepositorio turmaRepositorio;

	// Também "TEM UM" serviço de relatórios para delegar essa tarefa
	private GeradorDeRelatorios geradorDeRelatorios;

	// 2. Construtor (Injeção de Dependência)
	/**
	 * Construtor do Sistema. Ele RECEBE todas as suas "ferramentas" (dependências)
	 * de quem o criou (o Main/TesteAplicacao).
	 */
	public SistemaAcademico(UsuarioRepositorio userRepo, CursoRepositorio cursoRepo, TurmaRepositorio turmaRepo,
			GeradorDeRelatorios gerador) {
		this.usuarioRepositorio = userRepo;
		this.cursoRepositorio = cursoRepo;
		this.turmaRepositorio = turmaRepo;
		this.geradorDeRelatorios = gerador;
	}

	/**
	 * Lógica de negócio para autenticar um usuário. Coordena o Repositório e a
	 * Entidade.
	 */
	public Usuario fazerLogin(String login, String senha) {

		// 1. Pede ao Repositório para ENCONTRAR o usuário
		Usuario usuarioEncontrado = this.usuarioRepositorio.findByLogin(login);

		// 2. Verifica se o usuário existe
		if (usuarioEncontrado != null) {

			// 3. DELEGA a verificação da senha para o próprio objeto Usuario
			// (que herdou o método 'autenticar')
			if (usuarioEncontrado.autenticar(login, senha)) {
				System.out.println("Login efetuado! Bem-vindo, " + usuarioEncontrado.getNome());
				return usuarioEncontrado; // Sucesso!
			} else {
				// Login existe, mas a senha está errada
				System.out.println("Senha incorreta para o usuário " + login);
				return null;
			}
		}

		// 4. Se o repositório não encontrou ninguém com esse login
		System.out.println("Usuário com login '" + login + "' não encontrado.");
		return null;
	}

	public Double getMediaAlunoEmTurma(String loginAluno, int codigoTurma) {

		// 1. Validar Turma
		Turma turma = turmaRepositorio.findByTurma(codigoTurma);
		if (turma == null) {
			System.out.println("Erro: Turma não encontrada ao buscar média.");
			return null;
		}

		// 2. Validar Aluno
		Usuario usuarioAluno = usuarioRepositorio.findByLogin(loginAluno);
		if (usuarioAluno == null || !(usuarioAluno instanceof Aluno)) {
			System.out.println("Erro: Aluno não encontrado ao buscar média.");
			return null;
		}

		// 3. Delega a busca para a própria Turma
		// (Esta linha VAI DAR ERRO se você não fizer o Passo 2)
		return turma.getMediaDoAluno((Aluno) usuarioAluno);
	}

	/**
	 * Lógica de negócio para cadastrar um novo Aluno. Verifica se o login já existe
	 * antes de criar.
	 */
	public Aluno cadastrarAluno(String nome, String login, String senha, int matricula, String nomeCurso) {
		// Regra de negócio: Login não pode ser duplicado
		if (usuarioRepositorio.findByLogin(login) != null) {
			System.out.println("Erro: Login '" + login + "' já existe!");
			return null;
		}

		Aluno novoAluno = new Aluno(nome, login, senha, matricula, nomeCurso);
		usuarioRepositorio.cadastrarUsuario(novoAluno); // Salva no repositório
		System.out.println("Aluno cadastrado com sucesso!");
		return novoAluno;
	}

	/**
	 * Lógica de negócio para cadastrar um novo Professor.
	 */
	public Professor cadastrarProfessor(String nome, String login, String senha, String especialidade) {
		if (usuarioRepositorio.findByLogin(login) != null) {
			System.out.println("Erro: Login '" + login + "' já existe!");
			return null;
		}

		Professor novoProf = new Professor(nome, login, senha, especialidade);
		usuarioRepositorio.cadastrarUsuario(novoProf);
		System.out.println("Professor cadastrado com sucesso!");
		return novoProf;
	}

	/**
	 * Lógica de negócio para cadastrar um novo Curso.
	 */
	public Curso cadastrarCurso(String nome, int codigo, double cargaHoraria) {
		// Regra de negócio: Código do curso não pode ser duplicado
		if (cursoRepositorio.findByCurso(codigo) != null) {
			System.out.println("Erro: Código de curso '" + codigo + "' já existe!");
			return null;
		}

		Curso novoCurso = new Curso(nome, codigo, cargaHoraria);
		cursoRepositorio.cadastrarCurso(novoCurso);
		; // Salva no repositório de cursos
		System.out.println("Curso cadastrado com sucesso!");
		return novoCurso;
	}

	/**
	 * Lógica de negócio para criar uma Turma. Valida se o professor e o curso
	 * existem.
	 */
	public Turma criarTurma(int codigoTurma, String loginProfessor, int codigoCurso) {
		// 1. Validar Professor (deve existir e ser um Professor)
		Usuario usuarioProf = usuarioRepositorio.findByLogin(loginProfessor);
		if (usuarioProf == null || !(usuarioProf instanceof Professor)) {
			System.out.println("Erro: Professor com login '" + loginProfessor + "' não encontrado.");
			return null;
		}

		// 2. Validar Curso
		Curso curso = cursoRepositorio.findByCurso(codigoCurso);
		if (curso == null) {
			System.out.println("Erro: Curso com código '" + codigoCurso + "' não encontrado.");
			return null;
		}

		// 3. Validar Código da Turma
		if (turmaRepositorio.findByTurma(codigoTurma) != null) {
			System.out.println("Erro: Código de turma '" + codigoTurma + "' já existe!");
			return null;
		}

		// 4. Criar e salvar
		Turma novaTurma = new Turma(codigoTurma, (Professor) usuarioProf, curso);
		turmaRepositorio.cadastrarTurma(novaTurma);
		;
		System.out.println("Turma criada com sucesso!");
		return novaTurma;
	}
	
	/*
	 * Busca todas as turmas em que um aluno está matriculado.
	 */
	public List<Turma> getTurmasDoAluno(String loginAluno) {
        // 1. Encontrar o objeto Aluno
        Usuario usuario = usuarioRepositorio.findByLogin(loginAluno);
        if (usuario instanceof Aluno) {
            // 2. Chama o novo método do repositório
            return turmaRepositorio.findByAluno((Aluno) usuario);
        }
        // Se não for um aluno ou não for encontrado, retorna lista vazia
        return new ArrayList<>(); 
    }

	/**
	 * Lógica de negócio para matricular um Aluno em uma Turma. Valida se o aluno e
	 * a turma existem.
	 */
	public boolean matricularAlunoEmTurma(String loginAluno, int codigoTurma) {
		// 1. Validar Aluno
		Usuario usuarioAluno = usuarioRepositorio.findByLogin(loginAluno);
		if (usuarioAluno == null || !(usuarioAluno instanceof Aluno)) {
			System.out.println("Erro: Aluno com login '" + loginAluno + "' não encontrado.");
			return false;
		}

		// 2. Validar Turma
		Turma turma = turmaRepositorio.findByTurma(codigoTurma);
		if (turma == null) {
			System.out.println("Erro: Turma com código '" + codigoTurma + "' não encontrada.");
			return false;
		}

		// 3. DELEGA a ação para a própria Turma
		turma.matricularAluno((Aluno) usuarioAluno);
		// (O método matricularAluno da Turma já imprime o sucesso/erro)
		return true;
	}
	
	/**
     * NOVO MÉTODO (Serviço para a UI)
     * Busca os dados completos de matrícula (notas e média) de um aluno
     * em uma turma específica.
     */
    public Matricula getDadosMatricula(String loginAluno, int codigoTurma) {
        // 1. Encontrar o Aluno
        Usuario usuario = usuarioRepositorio.findByLogin(loginAluno);
        if (!(usuario instanceof Aluno)) {
            return null; // Aluno não encontrado
        }

        // 2. Encontrar a Turma
        Turma turma = turmaRepositorio.findByTurma(codigoTurma);
        if (turma == null) {
            return null; // Turma não encontrada
        }

        // 3. Chama o novo método da Turma
        return turma.getMatriculaDoAluno((Aluno) usuario);
    }

	/**
	 * Lógica de negócio para registrar uma Avaliação. Chamado por um Professor
	 * logado.
	 */
	public boolean registrarAvaliacao(int codigoTurma, String loginAluno, String descAvaliacao, double nota) {
		// 1. Validar Turma
		Turma turma = turmaRepositorio.findByTurma(codigoTurma);
		if (turma == null) {
			System.out.println("Erro: Turma não encontrada.");
			return false;
		}

		// 2. Validar Aluno
		Usuario usuarioAluno = usuarioRepositorio.findByLogin(loginAluno);
		if (usuarioAluno == null || !(usuarioAluno instanceof Aluno)) {
			System.out.println("Erro: Aluno não encontrado.");
			return false;
		}

		// 3. Criar a Avaliação (usando a validação da própria classe)
		Avaliacao avaliacao = new Avaliacao(nota, descAvaliacao);

		// 4. DELEGA a ação para a Turma
		turma.lancarNota((Aluno) usuarioAluno, avaliacao);
		return true;
	}

	/**
	 * Lógica de negócio para gerar relatórios gerais do sistema (Cursos e
	 * Usuários). DELEGA a impressão para o GeradorDeRelatorios.
	 */
	public void gerarRelatoriosGerais() {

		// 1. Prepara uma lista genérica de "Coisas Relatáveis"
		// (Lembrando que seu GeradorDeRelatorios aceita List<? extends Relatorio>)
		List<Relatorio> listaParaRelatorio = new ArrayList<>();

		// 2. Adiciona TODOS os Cursos
		listaParaRelatorio.addAll(cursoRepositorio.findAll());

		// 3. Adiciona TODOS os Usuários (Alunos e Professores)
		listaParaRelatorio.addAll(usuarioRepositorio.findAll());

		// 4. DELEGA a impressão para o serviço especializado
		geradorDeRelatorios.imprimirRelatoriosEmLote(listaParaRelatorio);
	}

	/**
	 * Lógica de negócio para gerar relatórios gerais do sistema. DELEGA a impressão
	 * para o GeradorDeRelatorios.
	 */
	public void gerarRelatorioDeUsuariosSeparados() {
		System.out.println("\n--- INICIANDO RELATÓRIO DE USUÁRIOS ---");

		// 1. Pede ao Repositório a lista SÓ de professores
		List<Professor> professores = usuarioRepositorio.findAllProfessores();

		// 2. Pede ao Repositório a lista SÓ de alunos
		List<Aluno> alunos = usuarioRepositorio.findAllAlunos();

		// 3. Imprime a primeira seção (delegando ao Gerador)
		System.out.println("\n--- SEÇÃO: PROFESSORES CADASTRADOS (" + professores.size() + ") ---");
		// Graças à Etapa 2, podemos passar a List<Professor> diretamente!
		geradorDeRelatorios.imprimirRelatoriosEmLote(professores);

		// 4. Imprime a segunda seção (delegando ao Gerador)
		System.out.println("\n--- SEÇÃO: ALUNOS CADASTRADOS (" + alunos.size() + ") ---");
		// Graças à Etapa 2, podemos passar a List<Aluno> diretamente!
		geradorDeRelatorios.imprimirRelatoriosEmLote(alunos);

		System.out.println("--- FIM DA LISTA  ---");
	}
}