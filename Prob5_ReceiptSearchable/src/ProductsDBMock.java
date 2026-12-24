import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsDBMock implements ProductsDB{

    private List<Product> db;

    private static class Product{
        private String prodID;
        private BigDecimal price;
        private int units;

        Product(String prodID, BigDecimal price, int units){
            this.prodID = prodID;
            this.price = price;
            this.units = units;
        }

        String getProdID(){ return this.prodID; }
        BigDecimal getPrice(){ return this.price; }
        int getUnits(){ return this.units; }
    }

    public ProductsDBMock(){
        this.db = new ArrayList<>();
        generateMockDB();
    }

    private void generateMockDB(){
        Product prod1 = new Product("12345", new BigDecimal("5.50"), 50);
        Product prod2 = new Product("44444", new BigDecimal("3.33"), 300);
        Product prod3 = new Product("11111", new BigDecimal("70"), 2);
        Product prod4 = new Product("50001", new BigDecimal("0.99"), 0);

        db.add(prod1);
        db.add(prod2);
        db.add(prod3);
        db.add(prod4);
    }

    public BigDecimal getPrice(String prodID, int numUnits) throws DoesNotExistException {
        for (Product product : db) {
            if (product.getProdID().equals(prodID)) {
                if ((product.getUnits() - numUnits) < 0){
                    throw new NoUnitsLeftException("Not enough units left for this product: " + prodID);
                }
                product.units -= numUnits;
                return product.getPrice();
            }
        }
        throw new DoesNotExistException("Product does not exist: " + prodID);
    }
}
