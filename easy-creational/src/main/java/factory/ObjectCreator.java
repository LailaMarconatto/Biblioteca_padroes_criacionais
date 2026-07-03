package factory;

/**
 * Interface funcional responsável pela criação
 * de objetos.
 *
 * @param <T> Tipo produzido.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
@FunctionalInterface
public interface ObjectCreator<T> {

    /**
     * Cria um novo objeto.
     *
     * @return objeto criado.
     */
    T create();

}