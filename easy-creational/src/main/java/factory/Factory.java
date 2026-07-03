package factory;                       

/**
 * Define as operações básicas de uma fábrica genérica.
 *
 * @param <T> Tipo base dos objetos produzidos.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public interface Factory<T> {

    /**
     * Registra um novo criador.
     *
     * @param key chave de identificação.
     * @param creator responsável pela criação.
     */
    void register(String key, ObjectCreator<T> creator);

    /**
     * Cria um objeto.
     *
     * @param key chave desejada.
     * @return objeto criado.
     */
    T create(String key);

    /**
     * Remove um criador.
     *
     * @param key chave.
     */
    void remove(String key);

    /**
     * Remove todos os criadores.
     */
    void clear();

    /**
     * Verifica se existe um criador.
     *
     * @param key chave.
     * @return true caso exista.
     */
    boolean contains(String key);
    
    /**
     * Retorna a quantidade de criadores registrados.
     *
     * @return quantidade de registros.
     */
    int size();
}