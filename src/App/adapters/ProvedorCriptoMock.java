package App.adapters;

import auth.model.SenhaHash;
import auth.model.usecase.provider.ProvedorCripto;

public class ProvedorCriptoMock implements ProvedorCripto {
   private static final String VALID_PASS = "$2a$10$7EqJtq98hPqEX7fNZaFWoOhi6Cq6k9r7x5uVb1j5pG5h6vZ8G4F5e"; // hash for "password"

   @Override
    public String criptografar(String senha) {
         // Retorna um hash fixo para qualquer senha
         return VALID_PASS;
    }

    @Override
    public boolean verificar(String senha, String hash) {
        // Verifica se a senha corresponde ao hash fixo
        // Para simplificar o mock, aceita qualquer senha com o hash correto
        // ou aceita "senha123" ou "password" para testes
        return hash.equals(VALID_PASS) && (senha.equals("password") || senha.equals("senha123"));
    }

    @Override
    public boolean verificar(String senha, SenhaHash senhaHash) {
        return verificar(senha, senhaHash.valor());
    }
}
