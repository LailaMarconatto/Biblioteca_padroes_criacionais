package util;

import java.lang.reflect.Field;

import exceptions.PrototypeException;

/**
 * Classe utilitária responsável pela clonagem de objetos
 * utilizando Reflection.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public final class PrototypeUtils {

    /**
     * Impede instanciação.
     */
    private PrototypeUtils() {}

    /**
     * Cria uma cópia superficial (shallow copy) do objeto informado.
     *
     * @param object objeto a ser copiado
     * @param <T> tipo do objeto
     * @return cópia do objeto
     */
    public static <T> T copy(T object) {

        try {
            Class<?> clazz = object.getClass();

            @SuppressWarnings("unchecked")
            T copy = (T) clazz.getDeclaredConstructor().newInstance();
            Field[] fields = clazz.getDeclaredFields();

            for (Field field : fields) {
                field.setAccessible(true);
                field.set(copy, field.get(object));
            }

            return copy;

        } catch (Exception e) {
            throw new PrototypeException("Erro ao copiar objeto.",e);
        }

    }

}