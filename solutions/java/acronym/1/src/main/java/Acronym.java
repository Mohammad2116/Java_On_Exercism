import java.util.List;
import java.util.Locale;

class Acronym {
    private static final List<Character> SIGNAL_CHARACTERS =
            List.of(' ', '-', '_');
    private final StringBuilder acronym = new StringBuilder();

    Acronym(String phrase) {
        boolean endOfWord = true;
        for (int i = 0; i < phrase.length(); i++) {
            if(isSignal(phrase.charAt(i))){
                endOfWord = true;
                continue;
            }
            if(endOfWord) {
                acronym.append(phrase.charAt(i));
                endOfWord = false;
            }
        }

    }

    private boolean isSignal(char c) {
        return SIGNAL_CHARACTERS.contains(c);
    }

    String get() {
        return acronym.toString().toUpperCase(Locale.ROOT);
    }

}
