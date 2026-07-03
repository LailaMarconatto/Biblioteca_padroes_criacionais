package prototype;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import exceptions.PrototypeException;
import util.PrototypeUtils;

/**
 * Implementação genérica do padrão Prototype.
 *
 * Permite registrar objetos protótipos e criar cópias
 * deles utilizando Reflection.
 *
 * @param <T> Tipo dos objetos registrados.
 *
 * @author Laila Marconatto
 * @version 1.0
 */
public class PrototypeRegistry<T> implements Prototype<T> {

    /**
     * Armazena os protótipos registrados.
     */
    private final Map<String, T> prototypes = new ConcurrentHashMap<>();

    @Override
    public void register(String key, T prototype) {
        if (key == null || key.isBlank()) {
            throw new PrototypeException("A chave não pode ser vazia.");
        }

        if (prototype == null) {
            throw new PrototypeException("O protótipo não pode ser nulo.");
        }

        if (prototypes.containsKey(key)) {
            throw new PrototypeException("Já existe um protótipo registrado para a chave: " + key);
        }

        prototypes.put(key, prototype);
    }

    
    @Override
    public T clone(String key) {
        T prototype = prototypes.get(key);

        if (prototype == null) {
            throw new PrototypeException("Protótipo não encontrado: " + key);
        }

        return PrototypeUtils.copy(prototype);
    }

    @Override
    public void remove(String key) {
        prototypes.remove(key);
    }

    @Override
    public void clear() {
        prototypes.clear();
    }

    @Override
    public boolean contains(String key) {
        return prototypes.containsKey(key);
    }

    @Override
    public int size() {
        return prototypes.size();
    }

}