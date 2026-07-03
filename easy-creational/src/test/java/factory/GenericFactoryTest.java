package factory;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.FactoryException;

class GenericFactoryTest {

    private GenericFactory<Veiculo> factory;

    @BeforeEach
    void setup() {
        factory = new GenericFactory<>();
    }

    @Test
    void deveRegistrarUmCriador() {
        factory.register("carro", Carro::new);

        assertTrue(factory.contains("carro"));
    }

    @Test
    void deveCriarUmCarro() {
        factory.register("carro", Carro::new);

        Veiculo veiculo = factory.create("carro");

        assertNotNull(veiculo);
        assertEquals("Carro", veiculo.tipo());
    }

    @Test
    void deveCriarUmaMoto() {
        factory.register("moto", Moto::new);

        Veiculo veiculo = factory.create("moto");

        assertEquals("Moto", veiculo.tipo());
    }

    @Test
    void deveRemoverUmCriador() {
        factory.register("carro", Carro::new);

        factory.remove("carro");

        assertFalse(factory.contains("carro"));
    }

    @Test
    void deveLimparTodosOsCriadores() {
        factory.register("carro", Carro::new);
        factory.register("moto", Moto::new);

        factory.clear();

        assertEquals(0, factory.size());
    }

    @Test
    void deveRetornarQuantidadeDeCriadores() {
        factory.register("carro", Carro::new);
        factory.register("moto", Moto::new);

        assertEquals(2, factory.size());
    }

    @Test
    void deveLancarExcecaoQuandoCriadorNaoExiste() {
        assertThrows(FactoryException.class,() -> factory.create("aviao"));
    }

    @Test
    void deveLancarExcecaoQuandoChaveForNula() {
        assertThrows(FactoryException.class,() -> factory.register(null, Carro::new));
    }

    @Test
    void deveLancarExcecaoQuandoCriadorForNulo() {
        assertThrows(FactoryException.class,() -> factory.register("carro", null));
    }
    
    @Test
    void naoDevePermitirRegistroDuplicado() {
        factory.register("carro", Carro::new);

        assertThrows(FactoryException.class,() -> factory.register("carro", Moto::new));
    }

}