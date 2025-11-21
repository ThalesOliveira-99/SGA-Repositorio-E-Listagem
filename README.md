# 🎓 SGA - Sistema de Gestão Acadêmica

Bem-vindo ao **SGA (Sistema de Gestão Acadêmica)**. Este é um projeto desenvolvido em Java puro (Console Application) que simula o ecossistema de uma universidade, permitindo a interação entre Administradores, Professores e Alunos.

O projeto foi construído com foco em **Arquitetura em Camadas** e princípios sólidos de **Orientação a Objetos**.

## 🚀 Funcionalidades Principais

O sistema possui um controle de acesso baseado em perfis:

### 🛠️ Perfil Administrador
* **Gestão de Pessoas:** Cadastro de Alunos e Professores.
* **Gestão Acadêmica:** Cadastro de Cursos e Criação de Turmas.
* **Matrícula:** Associar alunos às turmas criadas.
* **Relatórios:** Visualização de relatórios gerais de cursos e usuários.

### 👨‍🏫 Perfil Professor
* **Lançamento de Notas:** Atribuir notas e avaliações aos alunos de suas turmas.
* **Cálculo Automático:** O sistema recalcula a média do aluno automaticamente após cada nota.

### 👨‍🎓 Perfil Aluno
* **Boletim:** Visualizar as turmas em que está matriculado.
* **Consultas:** Verificar suas notas parciais e média final em cada disciplina.

---

## 🏗️ Arquitetura e Tecnologias

Este projeto foi estruturado seguindo uma arquitetura profissional de 4 camadas para separação de responsabilidades:

* **☕ Java (JDK 17+)**: Linguagem principal.
* **Model (Entidades):** Representação dos dados (`Aluno`, `Professor`, `Curso`, `Turma`, `Matricula`).
* **Repository (Persistência):** Simulação de banco de dados em memória usando `ArrayList` e métodos de busca (`findBy...`).
* **Service (Regras de Negócio):** O "cérebro" do sistema (`SistemaAcademico`), responsável por validações, cálculos e orquestração.
* **UI (Interface):** Menus interativos via Console (`Scanner`) separados por perfil de usuário.

### 📚 Conceitos de POO Aplicados
* **Herança:** Classes `Aluno`, `Professor` e `Administrador` herdando de `Usuario`. Classes `CursoPresencial` e `CursoEAD` herdando de `Curso`.
* **Polimorfismo:** Interfaces `Autenticacao` e `Relatorio` permitindo comportamentos diferentes para o mesmo método.
* **Encapsulamento:** Proteção de atributos e uso de métodos de acesso.
* **Abstração:** Classes abstratas e Interfaces para definir contratos.

---

## 📦 Como Rodar o Projeto

### Pré-requisitos
* Java JDK 8 ou superior instalado.
* Uma IDE (Eclipse, IntelliJ, VS Code) ou terminal.

### Passo a Passo
1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git](https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git)
    ```
2.  **Importe o projeto** na sua IDE de preferência.
3.  **Localize a classe principal:**
    * Caminho: `src/modelo/aplicacao/TesteAplicacao.java`
4.  **Execute a classe `TesteAplicacao`**.

---

## 🎮 Guia de Uso (Fluxo Sugerido)

Ao iniciar o sistema, alguns dados de teste (Admin, Professor, Aluno e Curso) já são carregados automaticamente para facilitar.

### 1. Configuração Inicial (Como Admin)
1.  Faça login com usuário: `admin` e senha: `admin`.
2.  Vá em **"Criar Nova Turma"**. Associe o Professor *Admin Prof* ao Curso *Análise de Sistemas*.
3.  Vá em **"Matricular Aluno"**. Matricule o *Aluno Teste* na turma criada.
4.  Deslogue (Opção 0).

### 2. Atribuição de Notas (Como Professor)
1.  Faça login com usuário: `admin` (ele também é professor no teste).
2.  Escolha o **Menu Professor**.
3.  Vá em **"Lançar Nota"**. Digite o código da turma, o login do aluno (`aluno`) e a nota.
4.  Deslogue.

### 3. Visualização (Como Aluno)
1.  Faça login com usuário: `aluno` e senha: `aluno`.
2.  Escolha **"Ver Minhas Notas"**.
3.  Digite o código da turma para ver seu boletim completo e média atualizada.

---

## 🔮 Próximos Passos
* [ ]  Implementar persistência de dados (Banco de Dados MySQL).

---

## 👨‍💻 Autor

Desenvolvido por **Thales Oliveira da Silva** durante estudos de Orientação a Objetos e Arquitetura de Software.

Entre em contato!
* [LinkedIn](https://www.linkedin.com/in/thales-oliveira-587b19188/)
* [Email](Thales930@gmail.com)