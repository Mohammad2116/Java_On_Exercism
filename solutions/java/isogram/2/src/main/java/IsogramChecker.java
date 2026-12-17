import java.lang.reflect.Array;
import java.util.*;

class IsogramChecker {
    private static final Set<Character> IGNORE_CHARACTERS = Set.of(' ', '-');

    boolean isIsogram(String phrase) {
        if (phrase == null || phrase.isEmpty()) {
            return true;
        }

        Set<Character> seen = new HashSet<>();
        for (char c : phrase.toLowerCase(Locale.ROOT).toCharArray()) {
            if (IGNORE_CHARACTERS.contains(c)) {
                continue;
            }
            if (!seen.add(c)) {
                return false; // قبلاً دیده شده بود → تکراریه
            }
        }
        return true;
    }

}
