class SqueakyClean {
    static String clean(String identifier) {
        identifier = identifier.replace(' ', '-');

        identifier = Pattern.compile("-([a-z])")
                .matcher(identifier)
                .replaceAll(m -> m.group(1).toUpperCase());

        StringBuilder cleaned = new StringBuilder(identifier.length());
        boolean capitalizeNext = false;
        for (int i = 0; i < identifier.length(); i++) {
            char c = identifier.charAt(i);
            c = switch (c) {
                case '4' -> 'a';
                case '3' -> 'e';
                case '0' -> 'o';
                case '1' -> 'l';
                case '7' -> 't';
                default -> c;
            };
            if (Character.isLetter(c)) {
                cleaned.append(c);
            }
        }

        return cleaned.toString();
    }
}
