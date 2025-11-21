package modelo.aplicacao;

import java.text.ParseException;
// Remova os imports de entidades que não são mais necessárias aqui

import modelo.entidade.Administrador;
import modelo.entidade.Aluno;
import modelo.entidade.Curso;
import modelo.entidade.Professor;
// Importa as Camadas
// Importa TODOS os repositórios
import modelo.repositorio.CursoRepositorio;
import modelo.repositorio.TurmaRepositorio;
import modelo.repositorio.UsuarioRepositorio;
import modelo.servico.GeradorDeRelatorios;
// Importa TODOS os serviços
import modelo.servico.SistemaAcademico;
import modelo.ui.MenuUI;

public class TesteAplicacao {

	public static void main(String[] args) throws ParseException {
		
		
		// 1.1 Crie todas as "gavetas" (Repositórios)
		UsuarioRepositorio repoUsuario = new UsuarioRepositorio();
		CursoRepositorio repoCurso = new CursoRepositorio();
		TurmaRepositorio repoTurma = new TurmaRepositorio();
		GeradorDeRelatorios servicoRelatorio = new GeradorDeRelatorios();
        
        // 1.2 Crie todas as "ferramentas" (Serviços)
       // GeradorDeRelatorios servicoRelatorio = new GeradorDeRelatorios();

		// 1.3 Crie o "cérebro" (Serviço Principal)
		//     e injete TODAS as ferramentas nele
		SistemaAcademico sistema = new SistemaAcademico(repoUsuario, repoCurso, repoTurma, servicoRelatorio);
		
		// 1.4 Crie a "tela" (UI)
		//     e injete o cérebro nela
		MenuUI menu = new MenuUI(sistema);

		// --- 2. POPULAÇÃO INICIAL (Opcional, para testes) ---
        //Criação dos usuários e curso para teste. Principalmente na hora do login 
		
		// 2.1 Cadastre o novo Administrador
        repoUsuario.cadastrarUsuario(
            new Administrador("Admin Thales", "thales.admin", "admin", "TI")
        );
        repoUsuario.cadastrarUsuario(
            new Professor("ThalesProf", "thalesProf", "prof", "Sistemas")
        );
        repoUsuario.cadastrarUsuario(
            new Aluno("Thales", "thales.oliveira", "1234", 1001, "ADS")
        );
        repoCurso.cadastrarCurso(
            new Curso("Analise de Sistemas", 101, 2800.0)
        );

		// --- 3. EXECUÇÃO (Liga o sistema) ---
		menu.iniciar();
	}
}