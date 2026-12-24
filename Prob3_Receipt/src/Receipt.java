import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private List<ReceiptLine> lines = new ArrayList<>();
    private BigDecimal total = BigDecimal.ZERO;
    private boolean isOpen = true;

    public void addLine(BigDecimal pricePerUnit, int num) throws IsClosedException{
        checkIsOpen();
        ReceiptLine line = new ReceiptLine(pricePerUnit, num);
        this.lines.add(line);
        this.total = line.getTotalLine().setScale(2, RoundingMode.HALF_UP).add(this.total);
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException{
        checkIsOpen();
        if(percent.compareTo(new BigDecimal(".5")) > 0){
            throw new AbusiveTaxesException("Taxes cannot be more than 50%");
        }
        BigDecimal taxes = this.total.multiply(percent);
        this.total = this.total.add(taxes).setScale(2, RoundingMode.HALF_UP);
        this.isOpen = false;
    }

    public BigDecimal getTotal(){
        return this.total;
    }

    private void checkIsOpen(){
        if(this.isOpen == false){ throw new IsClosedException("Receipt closed"); }
    }


    public void setIsOpen(boolean isOpen){
        this.isOpen = isOpen;
    }
}
