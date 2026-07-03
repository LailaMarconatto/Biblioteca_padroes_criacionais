package singleton;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SingletonRegistryTest {

    @BeforeEach
    void limparRegistro() {
        SingletonRegistry.clear();
    }

    @Test
    void deveRetornarSempreAMesmaInstancia() {
        TestObject obj1 = SingletonRegistry.getInstance(TestObject.class);

        TestObject obj2 = SingletonRegistry.getInstance(TestObject.class);

        assertSame(obj1, obj2);
    }

    @Test
    void deveArmazenarApenasUmaInstancia() {
        SingletonRegistry.getInstance(TestObject.class);

        SingletonRegistry.getInstance(TestObject.class);

        assertEquals(1, SingletonRegistry.size());
    }

    @Test
    void clearDeveRemoverTodasAsInstancias() {
        SingletonRegistry.getInstance(TestObject.class);

        SingletonRegistry.clear();

        assertEquals(0, SingletonRegistry.size());
    }

}