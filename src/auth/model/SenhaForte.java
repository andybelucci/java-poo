package auth.model;

public record SenhaForte(String valor) {

    public enum NivelForca {
        FRACA, MEDIA, FORTE, MUITO_FORTE
    }

    public SenhaForte {
        validar(valor);
    }

    private static void validar(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
        }
        if (valor.length() < 6) {
            throw new IllegalArgumentException("Senha deve ter no mínimo 6 caracteres");
        }
    }

    public NivelForca getNivelForca() {
        int pontos = 0;

        // Comprimento
        if (valor.length() >= 8)
            pontos++;
        if (valor.length() >= 12)
            pontos++;

        // Letras maiúsculas
        if (valor.matches(".*[A-Z].*"))
            pontos++;

        // Letras minúsculas
        if (valor.matches(".*[a-z].*"))
            pontos++;

        // Números
        if (valor.matches(".*\\d.*"))
            pontos++;

        // Caracteres especiais
        if (valor.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*"))
            pontos++;

        return switch (pontos) {
            case 0, 1, 2 -> NivelForca.FRACA;
            case 3, 4 -> NivelForca.MEDIA;
            case 5 -> NivelForca.FORTE;
            default -> NivelForca.MUITO_FORTE;
        };
    }

    public static void main(String[] args) {
        // Testes
        SenhaForte senha1 = new SenhaForte("123456");
        System.out.println("Senha '123456': " + senha1.getNivelForca());

        SenhaForte senha2 = new SenhaForte("Abc123");
        System.out.println("Senha 'Abc123': " + senha2.getNivelForca());

        SenhaForte senha3 = new SenhaForte("Abc123!@#");
        System.out.println("Senha 'Abc123!@#': " + senha3.getNivelForca());

        SenhaForte senha4 = new SenhaForte("Senha@Forte123");
        System.out.println("Senha 'Senha@Forte123': " + senha4.getNivelForca());
    }
}
