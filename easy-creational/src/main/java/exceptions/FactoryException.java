package exceptions;

/**
 * Exceção lançada quando ocorre algum erro relacionado ao
 * gerenciamento de fábricas de objetos.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public class FactoryException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public FactoryException(String message) {
        super(message);
    }

    public FactoryException(String message, Throwable cause) {
        super(message, cause);
    }

}
