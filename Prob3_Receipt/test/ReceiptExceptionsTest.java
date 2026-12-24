import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReceiptExceptionsTest {

    private Receipt receipt;
    private final BigDecimal price = new BigDecimal("10");
    private final BigDecimal percentage = new BigDecimal(".21");

    @BeforeEach
    void setUp(){
        this.receipt = new Receipt();
    }

    @Test
    void addLineReceiptClosed(){
        this.receipt.setIsOpen(false);
        assertThrows(IsClosedException.class, () -> receipt.addLine(price, 1));
    }

    @Test
    void addTaxesReceiptClosed(){
        this.receipt.setIsOpen(false);
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(percentage));
    }

    @Test
    void addAbusiveTaxTest(){
        receipt.addLine(new BigDecimal("10"),1);
        assertThrows(AbusiveTaxesException.class, ()-> receipt.addTaxes(new BigDecimal(".51")));
    }
}
