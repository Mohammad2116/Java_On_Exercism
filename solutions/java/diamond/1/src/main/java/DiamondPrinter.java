import java.util.ArrayList;
import java.util.List;

class DiamondPrinter {
    List<String> diamond = new ArrayList<>();

    List<String> printToList(char end) {
        diamond.clear();
        char start = 'A';
        char current = start;
        do{
            StringBuilder line = new StringBuilder();
            line.append(stringGenerator(' ', end - current));
            if(current == start)
                line.append(current);
            else {
                line.append(current);
                line.append(stringGenerator(' ', current - start));
                line.append(current);
            }
            line.append(stringGenerator(' ', end - current));
            diamond.add(line.toString());
            current++;
        }while(current <= end);
        if(diamond.size() == 1) return diamond;
        for(int i = diamond.size() / 2 - 1; i >= 0 ; i--){
            diamond.add(diamond.get(i));
        }
        return diamond;
    }

    private String stringGenerator(char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.repeat(String.valueOf(c), Math.max(0, i));
        return sb.toString();
    }

}
