class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        String digits = String.valueOf(numberToCheck);
        int digitSum = 0;
        for (int i = 0; i < digits.length(); i++) {
            double d = Integer.parseInt(digits.charAt(i) + "");
            digitSum += (int)(Math.pow(d, digits.length()));
        }
        return (digitSum == numberToCheck);
    }
}
