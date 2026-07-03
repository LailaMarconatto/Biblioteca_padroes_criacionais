package builder;

import exceptions.BuilderException;
import util.ReflectionUtils;

/**
 * Implementação genérica do padrão Builder utilizando Reflection.
 *
 * @param <T> Tipo do objeto construído.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public class GenericBuilder<T> implements ObjectBuilder<T> {

    /**
     * Instância que está sendo construída.
     */
    private final T instance;

    /**
     * Cria um Builder para a classe informada.
     *
     * @param clazz Classe desejada.
     */
    
    public GenericBuilder(Class<T> clazz) {
        try {
            this.instance = clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new BuilderException("Não foi possível criar a instância.",e);
        }
    }

    
    @Override
    public ObjectBuilder<T> with(String fieldName, Object value) {
        ReflectionUtils.setField(instance, fieldName, value);

        return this;
    }

    @Override
    public T build() {
        return instance;
    }

}