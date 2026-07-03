package builder;

/**
 * Define o comportamento de um construtor genérico de objetos.
 *
 * @param <T> Tipo do objeto construído.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public interface ObjectBuilder<T> {

    /**
     * Define um valor para um atributo do objeto.
     *
     * @param field Nome do atributo.
     * @param value Valor do atributo.
     * @return O próprio builder.
     */
    ObjectBuilder<T> with(String field, Object value);

    /**
     * Finaliza a construção.
     *
     * @return Objeto construído.
     */
    T build();

}