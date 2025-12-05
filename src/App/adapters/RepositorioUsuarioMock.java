package App.adapters;

import auth.model.Usuario;
import auth.model.usecase.provider.RepositorioUsuario;

import java.util.Map;
import java.util.HashMap;

public class RepositorioUsuarioMock implements RepositorioUsuario {

    private static final Map<String, Usuario> armazenamento = new HashMap<>();

    static {

        Usuario usuario = new Usuario(
                "João Silva",
                "joao.silva@exemplo.com",
                "$2y$13$JndT5wJL.rbXPl6T/feY4ukZEqcjb8lVTWqmkP0aZfysS/HLflelS");
        armazenamento.put(usuario.getId().toString(), usuario);
    }

    @Override
    public void salvar(Usuario usuario) {
        armazenamento.put(usuario.getId().toString(), usuario);
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        return armazenamento.values().stream()
                .filter(usuario -> usuario.getEmail().completo().equals(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void remover(Usuario usuario) {
        armazenamento.remove(usuario.getId().toString());

    }

}
