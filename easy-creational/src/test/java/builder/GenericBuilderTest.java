package builder;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GenericBuilderTest {

    @Test
    void deveConstruirObjeto() {

        Pessoa pessoa = Builders.of(Pessoa.class)
				                .with("nome", "Maria")
				                .with("idade", 30)
				                .build();

        assertEquals("Maria", pessoa.getNome());
        assertEquals(30, pessoa.getIdade());
    }

    @Test
    void deveLancarExcecaoQuandoCampoNaoExiste() {

        assertThrows(RuntimeException.class,
        				() -> Builders.of(Pessoa.class)
			                          .with("altura", 1.70)
			                          .build());
    }

}