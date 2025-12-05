package auth.model.usecase.provider;

import auth.model.Usuario;

public interface RepositorioUsuario {

    void salvar(Usuario usuario);

    Usuario buscarPorEmail(String email);

    void remover(Usuario usuario);

}
