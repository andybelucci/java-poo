package shared;

public record NomePessoa(String completo) {

    public NomePessoa {
        validar(completo);
    }

    private void validar(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da pessoa não pode ser vazio.");
        }

        String nomeLimpo = nome.trim();

        if (nomeLimpo.length() < 3) {
            throw new IllegalArgumentException("O nome da pessoa deve ter ao menos 3 caracteres.");
        }

        if (nomeLimpo.length() > 100) {
            throw new IllegalArgumentException("O nome da pessoa deve ter no máximo 100 caracteres.");

        }

        String[] partes = nomeLimpo.split("\\s+");
        if (partes.length < 2) {
            throw new IllegalArgumentException("O nome da pessoa deve conter ao menos nome e sobrenome.");
        }
    }

    public String getPrimeiroNome() {
        return completo.split("\\s+")[0];
    }

    public String getUltimoSobreNome() {
        String[] partes = completo.split("\\s+");
        return partes[partes.length - 1];
    }

    public String getIniciais() {
        String primeiroNome = getPrimeiroNome();
        String ultimoSobreNome = getUltimoSobreNome();

        char inicialPrimeiro = primeiroNome.charAt(0);
        char inicialUltimo = ultimoSobreNome.charAt(0);

        return String.valueOf(inicialPrimeiro).toUpperCase() + String.valueOf(inicialUltimo).toUpperCase();

    }

    public String getNomeCompleto() {
        return completo.trim();
    }

    public String getNomeFormal() {
        return getUltimoSobreNome() + ", " + getPrimeiroNome();
    }

    public String getSobreNome() {
        String[] partes = completo.trim().split("\\s+");
        StringBuilder sobreNome = new StringBuilder();

        for (int i = 1; i < partes.length; i++) {
            sobreNome.append(partes[i]);
            if (i < partes.length - 1) {
                sobreNome.append(" ");
            }
        }

        return sobreNome.toString();
    }

    public String getNomeAbreviado() {
        String[] partes = completo.trim().split("\\s+");
        StringBuilder nomeAbreviado = new StringBuilder();

        nomeAbreviado.append(partes[0]).append(" ");

        for (int i = 1; i < partes.length - 1; i++) {
            nomeAbreviado.append(partes[i].charAt(0)).append(". ");
        }

        nomeAbreviado.append(partes[partes.length - 1]);

        return nomeAbreviado.toString();
    }

    @Override
    public String toString() {
        return completo.trim();
    }

}
