package RMI;

import java.io.Serial;
import java.io.Serializable;

public class ProductX implements Serializable {
    public String id, code, discountCode;
    public int discount;

    @Serial
    private static final long serialVersionUID = 20171107;

    public ProductX(String id, String code, String discountCode, int discount){
        this.id = id;
        this.code = code;
        this.discountCode = discountCode;
        this.discount = discount;
    }

    public void updateDiscount(){
        int sum = 0;
        for (char c: discountCode.toCharArray()){
            if (Character.isDigit(c))
                sum += Character.getNumericValue(c);
        }
        this.discount = sum;
    }
}
