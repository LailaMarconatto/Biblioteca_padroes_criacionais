package util;

import java.lang.reflect.Field;

import exceptions.BuilderException;

/**
 * Classe utilitária para operações utilizando Reflection.
 *
 * Centraliza operações comuns de acesso a atributos,
 * evitando duplicação de código na biblioteca.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public final class ReflectionUtils {

    /**
     * Impede instanciação.
     */
    private ReflectionUtils() {}

    /**
     * Define o valor de um atributo.
     *
     * @param target objeto alvo
     * @param fieldName nome do atributo
     * @param value valor a ser atribuído
     */
    public static void setField(Object target, String fieldName, Object value) {

        try {
            Field field = target.getClass().getDeclaredField(fieldName);

            field.setAccessible(true);
            field.set(target, value);
        } catch (Exception e) {
            throw new BuilderException("Atributo '" + fieldName + "' não encontrado.",e);
        }

    }

    /**
     * Obtém o valor de um atributo.
     *
     * @param target objeto alvo
     * @param fieldName nome do atributo
     * @return valor do atributo
     */
    public static Object getField(Object target, String fieldName) {

        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);

            return field.get(target);
        } catch (Exception e) {
        	throw new BuilderException("Atributo '" + fieldName + "' não encontrado.",e);
        }

    }

    /**
     * Verifica se uma classe possui determinado atributo.
     *
     * @param clazz classe
     * @param fieldName nome do atributo
     * @return true caso exista
     */
    public static boolean hasField(
            Class<?> clazz,
            String fieldName) {

        try {
        	clazz.getDeclaredField(fieldName);

            return true;
        } catch (NoSuchFieldException e) {
            return false;
        }

    }

}