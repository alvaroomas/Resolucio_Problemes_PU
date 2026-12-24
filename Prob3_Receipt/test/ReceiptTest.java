import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp(){
        this.receipt = new Receipt();
    }

    @Test
    void addFirstLineJustOneUnitTest(){
        receipt.addLine(new BigDecimal("3.33"), 1);
        assertEquals(new BigDecimal("3.33"), receipt.getTotal());
    }

    @Test
    void addFirstLineMoreThanAUnitTest(){
        receipt.addLine(new BigDecimal("3.33"), 3);
        assertEquals(new BigDecimal("9.99"), receipt.getTotal());
    }

    @Test
    void addMultipleElementsTest(){
        receipt.addLine(new BigDecimal("2.05"),10);
        receipt.addLine(new BigDecimal("99.99"), 1);
        receipt.addLine(new BigDecimal("50"), 3);

        assertEquals(new BigDecimal("270.49"), receipt.getTotal());
    }

    @Test
    void addTaxesNoElementTest(){
        receipt.addTaxes(new BigDecimal(".21"));
        assertEquals(0, new BigDecimal("0").compareTo(receipt.getTotal()));
    }

    @Test
    void addTaxesSingleElement(){
        receipt.addLine(new BigDecimal("10"),2);
        receipt.addTaxes(new BigDecimal(".21"));
        assertEquals(0, new BigDecimal("24.2").compareTo(receipt.getTotal()));
    }

    @Test
    void addTaxesMultipleElements(){
        receipt.addLine(new BigDecimal("33.33"),3);
        receipt.addLine(new BigDecimal("100"), 2);
        receipt.addLine(new BigDecimal("22.50"), 2);
        receipt.addTaxes(new BigDecimal(".5"));

        assertEquals(0, new BigDecimal("517.49").compareTo(receipt.getTotal()));
    }

}
