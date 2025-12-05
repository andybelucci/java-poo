package auth.model;

import java.util.regex.Pattern;

public record SenhaHash(String valor) {

    private static final Pattern BCRY_PATTERN = Pattern.compile(
            "^\\$2[ayb]\\$[0-9]{2}\\$[./0-9A-Za-z]{53}$");

    public SenhaHash {
        validar(valor);

    }

    private void validar(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
        }
        if (!BCRY_PATTERN.matcher(valor).matches()) {
            throw new IllegalArgumentException("Senha inválida: deve ser um formato válido");
        }
    }

    private boolean isValid() {
        return BCRY_PATTERN.matcher(valor).matches();
    }

    public static boolean isValidHash(String hash) {
        if (hash == null || hash.isBlank()) {
            return false;
        }
        return BCRY_PATTERN.matcher(hash).matches();
    }

    public String getVersaoAlgoritmo() {
        if (valor.startsWith("$2a$")) {
            return "2a";
        } else if (valor.startsWith("$2b$")) {
            return "2b";
        } else if (valor.startsWith("$2y$")) {
            return "2y";
        } else {
            throw new IllegalStateException("Hash não segue o formato BCrypt esperado.");
        }
    }

    public String getSalt() {
        return valor.substring(0, 29);
    }

    public String getMascarado() {
        if (valor.length() < 15) {

            return "***************".repeat(valor.length());
        }
        return valor.substring(0, 6) + "***************" + valor.substring(valor.length() - 6);
    }

    public boolean temRoundsAdequados() {
        return getRounds() >= 10;
    }

    private int getRounds() {
        // Extrai os rounds do hash BCrypt (posição 4-5)
        // Formato: $2y$13$...
        String roundsStr = valor.substring(4, 6);
        return Integer.parseInt(roundsStr);
    }

    public String getClassificacaoSeguranca() {
        int rounds = getRounds();
        if (rounds < 10) {
            return "BAIXA";
        } else if (rounds <= 12) {
            return "MÉDIA";
        } else {
            return "ALTA";
        }
    }

    public boolean iguallA(SenhaHash outra) {
        return this.valor.equals(outra.valor);
    }

    @Override
    public String toString() {
        return getMascarado();
    }
}
