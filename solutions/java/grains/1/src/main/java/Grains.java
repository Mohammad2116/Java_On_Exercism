import java.math.BigDecimal;
import java.math.BigInteger;

class Grains {

    BigInteger grainsOnSquare(final int square) {
        if(square < 1 || square > 64) throw  new IllegalArgumentException("square must be between 1 and 64");
        return BigInteger.TWO.pow(square - 1);
    }

    BigInteger grainsOnBoard() {
        BigInteger grainsOnSquare = BigInteger.ONE;
        for(int i = 2; i <= 64; i++) {
            grainsOnSquare = grainsOnSquare.add(grainsOnSquare(i));
        }
        return grainsOnSquare;
    }

}
