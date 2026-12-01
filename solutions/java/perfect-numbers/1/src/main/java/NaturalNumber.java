class NaturalNumber {
    private final Classification classification;

    NaturalNumber(int number) {
        if (number <= 0) throw new IllegalArgumentException("You must supply a natural number (positive integer)");
        classification = classify(number);
    }

    private Classification classify(int number) {
        int sumOfAliquots = sumOfAliquots(number);
        if (sumOfAliquots == number)
            return Classification.PERFECT;
        else if(sumOfAliquots < number)
            return Classification.DEFICIENT;
        else
            return Classification.ABUNDANT;
    }

    private int sumOfAliquots(int number) {
        int sumOfAliquots = 0;
        for(int i = 1; i <= number / 2; i++) {
            if(number % i == 0) sumOfAliquots += i;
        }
        return sumOfAliquots;
    }

    Classification getClassification() {
        return classification;
    }
}
