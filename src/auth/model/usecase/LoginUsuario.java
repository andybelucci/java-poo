package auth.model.usecase;

import auth.model.Usuario;
import auth.model.usecase.provider.ProvedorCripto;
import shared.CasoDeUso;

public class LoginUsuario implements CasoDeUso<LoginUsuario.Entrada, Usuario> {
    public record Entrada(String email, String senha) {
    }

    private final RespositorioUsuario repositorioUsuario;
    private final ProvedorCripto provedorCripto;

    public LoginUsuario(RespositorioUsuario repositorioUsuario, ProvedorCripto provedorCripto) {
        this.repositorioUsuario = repositorioUsuario;
        this.provedorCripto = provedorCripto;
    }

    @Override
    public Usuario execute(Entrada entrada) {
        // O Caso de Uso e um Orquestrador que coordena a logica de login do usuario
        // Aqui voce pode adicionar validacoes, chamadas a repositorios, etc.
        String email = entrada.email();
        String senha = entrada.senha();

        Usuario usuario = repositorioUsuario.buscarPorEmail(email);
        boolean senhaValida = usuario != null && provedorCripto.verificar(senha, usuario.getSenha());
        if (!senhaValida) {
            throw new RuntimeException("Email ou senha invalidos");
        }
        return usuario.semSenha();
    }

    public Usuario executar(Entrada entrada) {
        return execute(entrada);
    }

}
