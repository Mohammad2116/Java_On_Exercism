class PrimeCalculator {

    int nth(int nth) {
        if (nth <= 0) {
            throw new IllegalArgumentException("nth must be greater than zero");
        }

        int primeCount = 0;
        for (int candidate = 2; ; candidate++) {
            if (isPrime(candidate) && ++primeCount == nth) {
                return candidate;
            }
        }
    }

    private boolean isPrime(int number) {
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
