package prototype;

/**
 * Define as operações básicas para gerenciamento
 * de protótipos.
 *
 * @param <T> Tipo dos objetos registrados.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public interface Prototype<T> {

    /**
     * Registra um protótipo.
     *
     * @param key chave de identificação
     * @param prototype objeto protótipo
     */
    void register(String key, T prototype);

    /**
     * Retorna uma cópia do protótipo registrado.
     *
     * @param key chave do protótipo
     * @return cópia do objeto
     */
    T clone(String key);

    /**
     * Remove um protótipo.
     *
     * @param key chave
     */
    void remove(String key);

    /**
     * Remove todos os protótipos.
     */
    void clear();

    /**
     * Verifica se existe um protótipo registrado.
     *
     * @param key chave
     * @return true caso exista
     */
    boolean contains(String key);

    /**
     * Retorna a quantidade de protótipos registrados.
     *
     * @return quantidade
     */
    int size();

}