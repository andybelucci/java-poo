import App.adapters.ProvedorCriptoMock;
import App.adapters.RespositorioUsuarioMock;
import auth.model.usecase.LoginUsuario;

void main() {
    LoginUsuario casoDeUso = new LoginUsuario(
            new RespositorioUsuarioMock(),
            new ProvedorCriptoMock());

    var entrada = new LoginUsuario.Entrada("joao.silva@examplo.com", "senha123");
    var saida = casoDeUso.executar(entrada);

    IO.println("Login realizado: " + saida.getNome().completo());
    IO.println("Email: " + saida.getEmail().completo());
    IO.println("ID " + saida.getId());

    /*
     * Usuario usuario = new Usuario(
     * "João Silva",
     * "joao.silva@example.com",
     * "$2y$13$JndT5wJL.rbXPl6T/feY4ukZEqcjb8lVTWqmkP0aZfysS/HLflelS");
     * 
     * IO.println("ID: " + usuario.getId());
     * IO.println("Nome: " + usuario.getNome().completo());
     * IO.println("Email: " + usuario.getEmail().completo());
     * IO.println("Usuário: " + usuario.getEmail().getUsuario());
     * IO.println("Domínio: " + usuario.getEmail().getDominio());
     * IO.println("Senha: " + usuario.getSenha().getClassificacaoSeguranca());
     */

}
