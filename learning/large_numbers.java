import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class large_numbers{
    public static void main(String[] args){
        BigInteger a = new BigInteger(String.valueOf(Long.MAX_VALUE));
        System.out.println(a.multiply(new BigInteger("1")));
        System.out.println(a.multiply(new BigInteger("10000000000000")));

        BigDecimal b = new BigDecimal(String.valueOf(123.0006));
        System.out.println(
            b.divide(
                new BigDecimal(String.valueOf(0.33333333)), 
                10,
                RoundingMode.HALF_DOWN
            ));
    }
}