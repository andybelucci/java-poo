package auth.model.usecase.provider;

import auth.model.SenhaHash;

public interface ProvedorCripto {

    String criptografar(String senha);

    boolean verificar(String senha, String hash);

    boolean verificar(String senha, SenhaHash senha2);

}
