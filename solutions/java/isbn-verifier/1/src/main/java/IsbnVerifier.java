class IsbnVerifier {


    boolean isValid(String stringToVerify) {
        if (stringToVerify == null) {
            return false;
        }

        String isbn = stringToVerify.replace("-", "");

        if (!isbn.matches("[0-9]{9}[0-9X]")) {
            return false;
        }

        int sum = 0;
        for (int i = 0; i < isbn.length(); i++) {
            char c = isbn.charAt(i);
            int value = (c == 'X') ? 10 : (c - '0');
            sum += value * (10 - i);
        }

        return sum % 11 == 0;
    }

}
