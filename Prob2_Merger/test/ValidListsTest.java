import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ValidListsTest {

    private Merger merger;

    @BeforeEach
    void setUp(){
        this.merger = new Merger();
    }

    @Test
    void oneElementListsTest(){
        assertEquals(Arrays.asList(1,2), merger.mergeSorted(Arrays.asList(1), Arrays.asList(2)));
    }

    @Test
    void invalidListNumberRepeatedTest(){
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(Arrays.asList(1,1,2,3), Arrays.asList(1)));
    }

    @Test
    void invalidListNotIncreasingTest(){
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(Arrays.asList(1), Arrays.asList(3,2,1)));
    }

    @Test
    void multipleElementListsTest(){
        assertEquals(Arrays.asList(0,1,2,3,4,5,6,7,8,9),
                merger.mergeSorted(Arrays.asList(0,2,4,6,8), Arrays.asList(1,3,5,7,9)));
    }
}
