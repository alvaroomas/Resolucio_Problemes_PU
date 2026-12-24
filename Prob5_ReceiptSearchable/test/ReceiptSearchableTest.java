import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReceiptSearchableTest {

    private ReceiptSearchable receipt;

    @BeforeEach
    void setUp(){
        this.receipt = new ReceiptSearchable();
    }

    @Test
    void addFirstLineTest(){
        receipt.addLine("12345", 50);
        assertEquals(0, new BigDecimal("275").compareTo(receipt.getTotal()));
    }

    @Test
    void addMultipleElementsTest(){
        receipt.addLine("12345", 1);
        receipt.addLine("44444", 3);
        receipt.addLine("11111", 1);

        assertEquals(0, new BigDecimal("85.49").compareTo(receipt.getTotal()));
    }

    @Test
    void addTaxesTest(){
        receipt.addLine("12345", 1);
        receipt.addLine("44444", 3);
        receipt.addLine("11111", 1);
        receipt.addTaxes(new BigDecimal(".1"));

        assertEquals(0, new BigDecimal("94.04").compareTo(receipt.getTotal()));
    }
}
