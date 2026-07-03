package factory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import exceptions.FactoryException;

/**
 * Implementação genérica do padrão Factory.
 *
 * Permite registrar criadores de objetos associados a uma chave
 * e instanciá-los posteriormente sem que o código cliente conheça
 * a implementação concreta.
 *
 * @param <T> tipo base dos objetos produzidos.
 *
 * @author Laila Marconatto
 * @version 1.0
 */

public class GenericFactory<T> implements Factory<T> {

    /**
     * Armazena todos os criadores registrados.
     */
    private final Map<String, ObjectCreator<T>> creators = new ConcurrentHashMap<>();

    @Override
    public void register(String key, ObjectCreator<T> creator) {
        if (key == null || key.isBlank()) {
            throw new FactoryException("A chave não pode ser vazia.");
        }

        if (creator == null) {
            throw new FactoryException("O criador não pode ser nulo.");
        }

        if (creators.containsKey(key)) {
            throw new FactoryException(
                "Já existe um criador registrado para a chave: " + key);
        }

        creators.put(key, creator);
    }

    
    @Override
    public T create(String key) {
        ObjectCreator<T> creator = creators.get(key);

        if (creator == null) {
            throw new FactoryException("Nenhum objeto registrado para a chave: " + key);
        }

        return creator.create();
    }

    @Override
    public void remove(String key) {
        creators.remove(key);
    }

    
    @Override
    public void clear() {
        creators.clear();
    }

    @Override
    public boolean contains(String key) {
        return creators.containsKey(key);
    }
    
    @Override
    public int size() {
        return creators.size();
    }

}
