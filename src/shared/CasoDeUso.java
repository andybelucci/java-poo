package shared;

public interface CasoDeUso<IN, OUT> {
    OUT execute(IN entrada);
}
