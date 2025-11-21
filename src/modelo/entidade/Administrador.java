package modelo.entidade;

public class Administrador extends Usuario {

    private String setor;

    public Administrador(String nome, String login, String senha, String setor) {
        super(nome, login, senha);
        this.setor = setor;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }


    /**
     * Identifica este usuário como um Administrador.
     */
    @Override
    public String getTipo() {
        return "Administrador";
    }

    /**
     * Lógica de autenticação (exatamente igual a Aluno/Professor).
     * Acessa os atributos 'protected' herdados de Usuario.
     */
    @Override
    public boolean autenticar(String login, String senha) {
        // Usamos o acesso direto aos atributos 'protected'
        if (this.login != null && this.login.equals(login) && 
            this.senha != null && this.senha.equals(senha)) {
            
            System.out.println("Autenticação de ADMIN bem-sucedida.");
            return true;
        }
        return false;
    }

    /**
     * Gera um relatório personalizado para o Administrador.
     */
    @Override
    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Relatório de Administrador ---\n");
        sb.append("Nome: ").append(this.getNome()).append("\n");
        sb.append("Login: ").append(this.getLogin()).append("\n");
        sb.append("Setor: ").append(this.setor).append("\n");
        sb.append("----------------------------------\n");
        return sb.toString();
    }
}