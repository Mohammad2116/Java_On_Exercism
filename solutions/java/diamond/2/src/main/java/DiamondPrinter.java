import java.util.ArrayList;
import java.util.List;

class DiamondPrinter {
    List<String> diamond = new ArrayList<>();

    List<String> printToList(char end) {
        diamond.clear();
        char start = 'A';
        char current = start;
        int outerSpace = end - start;;
        int midSpace = 0;
        do{
            StringBuilder line = new StringBuilder();
            line.append(stringGenerator(' ', outerSpace));
            line.append(current);
            line.append(stringGenerator(' ', midSpace));
            if(midSpace > 0) line.append(current);
            line.append(stringGenerator(' ', outerSpace));

            midSpace = (midSpace == 0) ? 1 : midSpace + 2;
            outerSpace --;
            current++;
            diamond.add(line.toString());
        }while(current <= end);

        diamond.addAll(List.copyOf(diamond).reversed());
        diamond.remove(diamond.size() / 2);

        return diamond;
    }

    private String stringGenerator(char c, int i) {
        return String.valueOf(c).repeat(Math.max(0, i));
    }

}
