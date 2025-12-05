package App.adapters;

import auth.model.Usuario;
import auth.model.usecase.RespositorioUsuario;

public class RespositorioUsuarioMock extends RespositorioUsuario {
    
    @Override
    public Usuario buscarPorEmail(String email) {
        // Retorna um usuário mock para testes
        if (email.equals("joao.silva@examplo.com")) {
            return new Usuario(
                "João Silva",
                "joao.silva@examplo.com",
                "$2a$10$7EqJtq98hPqEX7fNZaFWoOhi6Cq6k9r7x5uVb1j5pG5h6vZ8G4F5e"
            );
        }
        return null;
    }
}
