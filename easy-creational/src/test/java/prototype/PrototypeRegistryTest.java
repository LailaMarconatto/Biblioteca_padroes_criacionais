package prototype;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.PrototypeException;


class PrototypeRegistryTest {

    private PrototypeRegistry<Pessoa> registry;

    @BeforeEach
    void setup() {
        registry = new PrototypeRegistry<>();
    }

    @Test
    void deveRegistrarPrototype() {
        registry.register("pessoa", new Pessoa("Maria"));
        assertTrue(registry.contains("pessoa"));
    }

    @Test
    void deveClonarObjeto() {
        registry.register("pessoa", new Pessoa("Maria"));

        Pessoa copia = registry.clone("pessoa");

        assertEquals("Maria", copia.getNome());
    }

    @Test
    void copiaDeveSerOutroObjeto() {
        Pessoa original = new Pessoa("Maria");
        registry.register("pessoa", original);

        Pessoa copia = registry.clone("pessoa");

        assertNotSame(original, copia);
    }

    @Test
    void deveRemoverPrototype() {
        registry.register("pessoa", new Pessoa("Maria"));

        registry.remove("pessoa");

        assertFalse(registry.contains("pessoa"));
    }

    @Test
    void deveLimparRegistro() {
        registry.register("p1", new Pessoa("A"));
        registry.register("p2", new Pessoa("B"));

        registry.clear();

        assertEquals(0, registry.size());
    }

    @Test
    void deveLancarExcecaoQuandoPrototypeNaoExiste() {
        assertThrows(PrototypeException.class,() -> registry.clone("inexistente"));
    }

}