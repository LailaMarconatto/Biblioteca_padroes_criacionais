package exceptions;

/**
 * Exceção lançada quando ocorre algum erro durante
 * a construção de objetos.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public class BuilderException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BuilderException(String message) {
        super(message);
    }

    public BuilderException(String message, Throwable cause) {
        super(message, cause);
    }

}