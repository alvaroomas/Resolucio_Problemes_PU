import java.math.BigDecimal;
public interface ProductsDB{
    BigDecimal getPrice(String productId, int numUnits) throws DoesNotExistException;
}
