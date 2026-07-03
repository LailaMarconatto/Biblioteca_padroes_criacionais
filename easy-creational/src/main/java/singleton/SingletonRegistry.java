package singleton;

import java.lang.reflect.Constructor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import exceptions.SingletonException;

/**
 * Gerencia instâncias únicas (Singletons) de qualquer classe.
 *
 * Esta classe mantém um registro interno de objetos utilizando um
 * ConcurrentHashMap, garantindo que apenas uma instância de cada
 * classe seja criada durante a execução da aplicação.
 *
 * A criação das instâncias é realizada automaticamente por Reflection,
 * dispensando que o desenvolvedor implemente manualmente o padrão
 * Singleton em suas próprias classes.
 *
 * Esta classe é utilitária e não pode ser instanciada.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public final class SingletonRegistry {

    /**
     * Armazena todas as instâncias Singleton da aplicação.
     */
    private static final Map<Class<?>, Object> INSTANCES = new ConcurrentHashMap<>();

    /**
     * Construtor privado para impedir instanciação.
     */
    private SingletonRegistry() {}

    /**
     * Retorna uma única instância da classe informada.
     *
     * Caso ainda não exista, ela será criada automaticamente.
     *
     * @param clazz Classe desejada.
     * @param <T> Tipo da classe.
     * @return Instância única.
     */
    public static <T> T getInstance(Class<T> clazz) {
        return clazz.cast(INSTANCES.computeIfAbsent(clazz,SingletonRegistry::createInstance));
    }

    /**
     * Cria uma nova instância utilizando Reflection.
     *
     * @param clazz Classe a ser instanciada.
     * @return Nova instância.
     */
    private static Object createInstance(Class<?> clazz) {
        try {
            Constructor<?> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            
            return constructor.newInstance();
        } catch (Exception e) {
            throw new SingletonException("Não foi possível criar a instância de " + clazz.getSimpleName(),e);
        }

    }

    /**
     * Remove todas as instâncias registradas.
     */
    public static void clear() {
        INSTANCES.clear();
    }

    /**
     * Retorna a quantidade de Singletons registrados.
     *
     * @return quantidade de instâncias.
     */
    public static int size() {
        return INSTANCES.size();
    }
    
    /**
     * Verifica se existe uma instância registrada para a classe.
     *
     * @param clazz Classe desejada.
     * @return true caso exista.
     */
    public static boolean contains(Class<?> clazz) {
        return INSTANCES.containsKey(clazz);
    }

}