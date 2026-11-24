
import exceptions.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testInterfaces.DictionaryInterfaceTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OneWordDictionaryTest implements DictionaryInterfaceTest {

    private Dictionary dictionary;

    @BeforeEach
    public void setUp(){
        this.dictionary = new DictionaryImpl();
        this.dictionary.defineWord("hola", "def.1 hola");
        this.dictionary.defineWord("hola", "def.2 hola");
    }

    @Test
    @Override
    public void getInexistentWordExceptionTest(){
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("inexistent");
        });
    }

    @Test
    @Override
    public void getWordDefinitionsTest(){
        List<String> definitions = dictionary.getDefinitions("hola");
        assertEquals(1, this.dictionary.size());
        assertEquals(2, definitions.size());
        assertTrue(definitions.contains("def.1 hola"));
        assertTrue(definitions.contains("def.2 hola"));
    }

    @Test
    @Override
    public void defineWordTest(){
        this.dictionary.defineWord("prova", "def. prova");

        assertEquals(2, this.dictionary.size());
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

    @Test
    @Override
    public void removeWordTest(){
        this.dictionary.removeWord("hola");

        assertEquals(0, this.dictionary.size());
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("hola");
        });
    }

}
