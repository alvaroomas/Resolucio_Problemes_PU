import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReceiptSearchableExceptionsTest {

    private ReceiptSearchable receipt;
    private final BigDecimal percentage = new BigDecimal(".21");

    @BeforeEach
    void setUp(){
        this.receipt = new ReceiptSearchable();
    }

    @Test
    void addLinesClosedReceiptTest(){
        receipt.setIsOpen(false);
        assertThrows(IsClosedException.class, ()-> receipt.addLine("44444", 5));
    }

    @Test
    void addLinesDoesNotExistTest(){
        assertThrows(DoesNotExistException.class, ()-> receipt.addLine("0",33));
    }

    @Test
    void addLinesNoUnitsLeftTest(){
        assertThrows(NoUnitsLeftException.class, ()-> receipt.addLine("11111", 3));
    }

    @Test
    void addTaxesClosedReceiptTest(){
        receipt.setIsOpen(false);
        assertThrows(IsClosedException.class, ()-> receipt.addTaxes(percentage));
    }
}
