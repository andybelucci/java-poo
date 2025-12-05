package shared;

public record Email(String completo) {

    public static String REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    public Email {

        if (completo == null || !completo.matches(REGEX)) {
            throw new IllegalArgumentException("Email inválido: ");

        }
    }

    public String getUsuario() {
        return completo.substring(0, completo.indexOf("@"));
    }

    public String getDominio() {
        return completo.substring(completo.indexOf("@") + 1);
    }

}
