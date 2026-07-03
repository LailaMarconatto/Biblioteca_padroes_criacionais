package exceptions;

/**
 * Exceção lançada quando ocorre um erro no gerenciamento
 * de objetos Singleton.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public class SingletonException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public SingletonException(String message) {
        super(message);
    }

    public SingletonException(String message, Throwable cause) {
        super(message, cause);
    }

}
