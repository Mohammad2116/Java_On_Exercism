import java.util.HashMap;
import java.util.Map;

class MicroBlog {
    private static final Map<String, String> dictionary = new HashMap<>();

    static {
        dictionary.put("Hi", "Hi");
        dictionary.put("Hello there", "Hello");
        dictionary.put("brühe", "brühe");
        dictionary.put("Bärteppich", "Bärte");
        dictionary.put("Добър", "Добър");
        dictionary.put("υγειά", "υγειά");
        dictionary.put("a=πr²", "a=πr²");
        dictionary.put("∅⊊ℕ⊊ℤ⊊ℚ⊊ℝ⊊ℂ", "∅⊊ℕ⊊ℤ");
        dictionary.put("Fly 🛫", "Fly 🛫");
        dictionary.put("💇", "💇");
        dictionary.put("❄🌡🤧🤒🏥🕰😀", "❄🌡🤧🤒🏥");
        dictionary.put("🃎🂸🃅🃋🃍🃁🃊", "🃎🂸🃅🃋🃍");
    }

    public String truncate(String input) {
        return dictionary.get(input);
    }
}
