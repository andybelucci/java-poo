package auth.model;

import java.util.UUID;

import shared.Email;
import shared.Entidade;
import shared.NomePessoa;

public class Usuario extends Entidade {
    private final NomePessoa nome;
    private final Email email;
    private final SenhaHash senha;

    public Usuario(String nome, String email) {
        this(null, nome, email, null);
    }

    public Usuario(String nome, String email, String senha) {
        this(null, nome, email, senha);
    }    

    public Usuario(UUID id, String nome, String email, String senha) {

        super(id);
        this.nome = new NomePessoa(nome);
        this.email = new Email(email);
        this.senha = senha != null ? new SenhaHash(senha) : null;
    }

    public NomePessoa getNome() {
        return nome;
    }

    public Email getEmail() {
        return email;
    }

    public SenhaHash getSenha() {
        return senha;
    }

    public Usuario semSenha() {
        return new Usuario(this.getId(), this.nome.completo(), this.email.completo(), null);
    }

}

