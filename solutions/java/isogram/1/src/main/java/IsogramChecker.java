import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

class IsogramChecker {
    private static List<Character> IGNORE_CHARACTERS = List.of(' ', '-');

    boolean isIsogram(String phrase) {
        if (phrase == null || phrase.isEmpty()) {return true;}
        List<Character> chars = phrase
                .toLowerCase(Locale.ROOT)
                .chars()
                .mapToObj(c -> (char) c)
                .toList();

        for (char character : chars){
            if(isIgnoreCharacter(character)) continue;
            if (chars.stream()
                    .filter(c -> c == character)
                    .count() > 1) {
                return false;
            }
        }
        return true;
    }

    private boolean isIgnoreCharacter(char ch) {
        return IGNORE_CHARACTERS.stream().anyMatch(c -> c == ch);
    }

}
