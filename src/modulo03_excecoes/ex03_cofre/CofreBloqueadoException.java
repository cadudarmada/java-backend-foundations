package modulo03_excecoes.ex03_cofre;

public class CofreBloqueadoException extends RuntimeException {
    public CofreBloqueadoException(String message) {
        super(message);
    }
}
