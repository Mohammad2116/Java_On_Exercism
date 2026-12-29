class LuhnValidator {

    boolean isValid(String candidate) {
        int digitCount = 0;
        long sum = 0;
        for (int i = candidate.length() - 1; i >= 0; i--) {
            char ch = candidate.charAt(i);
            if (ch == ' ')
                continue;

            if (ch < '0' || ch > '9') return false;

            int digit = ch - '0';
            if (digitCount % 2 == 1) {
                digit *= 2;
                if (digit > 9) digit -= 9;
            }
            sum += digit;
            digitCount++;
        }
        return digitCount > 1 && sum % 10 == 0;
    }

}
