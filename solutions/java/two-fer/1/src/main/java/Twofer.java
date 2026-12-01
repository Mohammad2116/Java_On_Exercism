public class Twofer {
    public String twofer(String name) {
        if(name == null || toString().isEmpty()) {
            return "One for you, one for me.";
        }
        return String.format("One for %s, one for me.", name);
    }
}
