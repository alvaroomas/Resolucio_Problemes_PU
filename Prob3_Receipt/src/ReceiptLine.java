import java.math.BigDecimal;
import java.math.RoundingMode;

public class ReceiptLine {

    private int units;
    private BigDecimal pricePerUnit;
    private BigDecimal totalLine;

    public ReceiptLine(BigDecimal pricePerUnit, int num) throws IllegalArgumentException{
        if(pricePerUnit.compareTo(BigDecimal.ZERO) < 0){    //Recordar, menor que 0 significa que el primer element és menor!
            throw new IllegalArgumentException("Price per unit cannot be negative");
        }
        if(num <= 0){
            throw  new IllegalArgumentException("Number of units cannot be 0 or negative");
        }
        this.pricePerUnit = pricePerUnit.setScale(2, RoundingMode.HALF_UP);
        this.units = num;
        this.totalLine = this.pricePerUnit.multiply(BigDecimal.valueOf(this.units));
    }

    public BigDecimal getTotalLine(){
        return this.totalLine;
    }
}
