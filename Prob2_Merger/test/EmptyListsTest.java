import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmptyListsTest {

    private Merger merger;

    @BeforeEach
    void setUp(){
        merger = new Merger();
    }

    @Test
    void bothEmptyLists(){
        List<Integer> result = merger.mergeSorted(Collections.emptyList(), Collections.emptyList());

        assertTrue(result.isEmpty());
    }

    @Test
    void oneEmptyOtherNot(){
        List<Integer> result = merger.mergeSorted(Collections.emptyList(), Collections.singletonList(33));

        assertEquals(Collections.singletonList(33), result);
    }

    @Test
    void oneEmptyOtherInvalid(){
        List<Integer> invalidList = Arrays.asList(5,1);

        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(Collections.emptyList(), invalidList));
    }

}
