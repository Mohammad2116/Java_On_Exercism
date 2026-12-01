import java.util.ArrayList;
import java.util.List;

public class LanguageList {
    private final List<String> languages = new ArrayList<>();

    public boolean isEmpty() {

        return languages.isEmpty();
    }

    public void addLanguage(String language) {
        if(language instanceof String && !language.isEmpty()) {
            if(!languages.contains(language)) {
                languages.add(language);
            } else {
                throw new IllegalArgumentException("Language " + language + " already exists");
            }
        } else {
            throw new IllegalArgumentException("Language must be a non-empty string");
        }
    }

    public void removeLanguage(String language) {
        if(language instanceof String && !language.isEmpty()) {
            if(languages.contains(language)) {
                languages.remove(language);
            } else {
                throw new IllegalArgumentException("Language " + language + " does not exist");
            }
        } else {
            throw new IllegalArgumentException("Language must be a non-empty string");
        }
    }

    public String firstLanguage() {
        if (languages.isEmpty()) {
            throw new IllegalStateException("Language list is empty");
        }
        return languages.get(0);
    }

    public int count() {
        return languages.size();
    }

    public boolean containsLanguage(String language) {
        if(language instanceof String && !language.isEmpty()) {
            return languages.contains(language);
        } else {
            throw new IllegalArgumentException("Language must be a non-empty string");
        }
    }

    public boolean isExciting() {
        return languages.contains("Java") || languages.contains("Kotlin");
    }
}
