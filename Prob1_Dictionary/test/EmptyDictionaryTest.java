import exceptions.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmptyDictionaryTest implements testInterfaces.EmptyDictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    public void setUp(){
        this.dictionary = new DictionaryImpl();
    }

    @Test
    @Override
    public void getInexistentWordExceptionTest() {
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("hola");
        });
    }

    @Test
    @Override
    public void defineWordTest(){
        this.dictionary.defineWord("prova", "def. prova");

        assertEquals("def. prova",
                this.dictionary.getDefinitions("prova").get(0));
    }

    @Test
    @Override
    public void defineWordMultipleDefTest(){
        this.dictionary.defineWord("prova", "def.1 prova");
        this.dictionary.defineWord("prova", "def.2 prova");

        List<String> defs = this.dictionary.getDefinitions("prova");
        assertEquals(2, defs.size());
        assertTrue(defs.contains("def.1 prova"));
        assertTrue(defs.contains("def.2 prova"));
    }

}
