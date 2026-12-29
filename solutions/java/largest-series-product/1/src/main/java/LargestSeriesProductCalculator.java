class LargestSeriesProductCalculator {
    private final String inputNumber;

    LargestSeriesProductCalculator(String inputNumber) {
        this.inputNumber = inputNumber;
    }

    long calculateLargestProductForSeriesLength(int span) {
        if (span < 0 || span > inputNumber.length()) {
            throw new IllegalArgumentException("Span must be between 0 and the input length.");
        }
        if (!inputNumber.matches("\\d*")) {
            throw new IllegalArgumentException("String to search may only contain digits.");
        }
        if (span == 0) {
            return 1L;
        }

        long largest = 0L;
        for (int start = 0; start + span <= inputNumber.length(); start++) {
            long product = 1L;
            for (int i = start; i < start + span; i++) {
                product *= inputNumber.charAt(i) - '0';
            }
            largest = Math.max(largest, product);
        }
        return largest;
    }
}
