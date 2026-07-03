package builder;

/**
 * Classe utilitária responsável por fornecer instâncias de
 * {@link ObjectBuilder}.
 *
 * Centraliza a criação dos builders da biblioteca,
 * ocultando a implementação concreta do usuário.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public final class Builders {

    /**
     * Impede instanciação.
     */
    private Builders() {}

    /**
     * Cria um Builder para a classe informada.
     *
     * @param clazz classe do objeto a ser construído
     * @param <T> tipo do objeto
     * @return um novo ObjectBuilder
     */
    public static <T> ObjectBuilder<T> of(Class<T> clazz) {
        return new GenericBuilder<>(clazz);
    }

}