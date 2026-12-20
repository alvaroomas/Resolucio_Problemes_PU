import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReceiptLineTest {

    @Test
    void invalidPricePerUnitTest(){
        assertThrows(IllegalArgumentException.class, ()-> new ReceiptLine(new BigDecimal(-1), 3));
    }

    @Test
    void invalidNumberOfUnitsTest(){
        assertThrows(IllegalArgumentException.class, ()-> new ReceiptLine(new BigDecimal(3), 0));
    }

    //NO VA!?
    @Test
    void calculateTotalLineTest(){
        assertEquals(new BigDecimal(20.50), new ReceiptLine(new BigDecimal(20.50), 1).getTotalLine());
        assertEquals(new BigDecimal(25.00), new ReceiptLine(new BigDecimal(12.50), 2).getTotalLine());
        assertEquals(new BigDecimal(33.60), new ReceiptLine(new BigDecimal(11.1999), 3).getTotalLine());

    }

}
