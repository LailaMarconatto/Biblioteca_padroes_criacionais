package exceptions;

/**
 * Exceção lançada durante operações
 * relacionadas ao Prototype.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public class PrototypeException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public PrototypeException(String message) {
        super(message);
    }

    public PrototypeException(String message, Throwable cause) {
        super(message, cause);
    }

}