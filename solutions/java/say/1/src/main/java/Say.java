import java.util.HashMap;
import java.util.Map;

public class Say {
    Map<Integer, String> digitTable = Map.ofEntries(
            Map.entry(0, "zero"),
            Map.entry(1, "one"),
            Map.entry(2, "two"),
            Map.entry(3, "three"),
            Map.entry(4, "four"),
            Map.entry(5, "five"),
            Map.entry(6, "six"),
            Map.entry(7, "seven"),
            Map.entry(8, "eight"),
            Map.entry(9, "nine"),
            Map.entry(10, "ten"),
            Map.entry(11, "eleven"),
            Map.entry(12, "twelve"),
            Map.entry(13, "thirteen"),
            Map.entry(14, "fourteen"),
            Map.entry(15, "fifteen"),
            Map.entry(16, "sixteen"),
            Map.entry(17, "seventeen"),
            Map.entry(18, "eighteen"),
            Map.entry(19, "nineteen"),
            Map.entry(20, "twenty"),
            Map.entry(30, "thirty"),
            Map.entry(40, "forty"),
            Map.entry(50, "fifty"),
            Map.entry(60, "sixty"),
            Map.entry(70, "seventy"),
            Map.entry(80, "eighty"),
            Map.entry(90, "ninety"),
            Map.entry(100, "hundred"),
            Map.entry(200, "hundreds")
    );
    Map<Integer, String> positionTable = Map.ofEntries(
            Map.entry(0, ""),
            Map.entry(1, "thousand"),
            Map.entry(2, "million"),
            Map.entry(3, "billion")
    );

    public String say(long number) {
        if  (number < 0 || number > 999_999_999_999L) throw new IllegalArgumentException();
        int position = 0;
        int digits;
        StringBuilder result = new StringBuilder();
        do {
            digits = (int)(number % 1000);
            number /= 1000;

            if(digits == 0 && number != 0) {
                position++;
                continue;
            }

            result.insert(0, convertDigits(position, digits) + (position > 0 || number > 0 ? " ":""));
            position++;
        } while(number > 0);
        return result.toString().trim();
    }

    private String convertDigits(int position, int digits) {
        StringBuilder result = new StringBuilder();
        if(digits < 100)
                result.insert(0, convertTwoDigits(digits));
            else
                result.insert(0, convertThreeDigit(digits));

        return result.toString() + (position>0?" ":"") + positionTable.get(position);
    }

    private String convertTwoDigits(int digits) {
        // return ziro to nineteen
        if(digits < 20) return digitTable.get(digits);

        // return 20 to 99
        // return 20 - 30 - 40 - 50 - ... - 90
        if(digits % 10 == 0) return digitTable.get(digits);

        int tens = digits/10;
        int ones = digits % 10;
        return digitTable.get(tens * 10) + "-" + digitTable.get(ones);
    }


    private String convertThreeDigit(int digits) {
        int tempDigits = digits;
        int hundreds = (tempDigits / 100); tempDigits %= 100;
        int tensOnes = tempDigits;

        return digitTable.get(hundreds) + " " +
                (tensOnes > 0 ? "hundred " + convertTwoDigits(tensOnes) : "hundred");
    }

//    private String convertTwoDigits(int digits) {
//        if(digits < 20) return digitTable.get(digits);
//        int digits1 = digits % 10;
//        int digits2 = digits - digits1;
//        if(digits1 == 0) return digitTable.get(digits);
//        return digitTable.get(digits2) + "-" + digitTable.get(digits1);
//    }
}
