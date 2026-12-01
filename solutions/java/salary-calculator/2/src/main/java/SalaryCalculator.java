public class SalaryCalculator {
    private static final int PENALTY_THRESHOLD = 5;
    private static final int BONUS_THRESHOLD = 20;
    private static final int BONUS_MULTIPLE = 13;
    private static final int NORMAL_MULTIPLE = 10;
    private static final int BASE_SALARY = 1000;
    private static final int MAX_SALARY = 2000;

    public double salaryMultiplier(int daysSkipped) {
        return (daysSkipped >= PENALTY_THRESHOLD) ? 0.85 : 1.0;
    }

    public int bonusMultiplier(int productsSold) {
        return productsSold >= BONUS_THRESHOLD ? BONUS_MULTIPLE : NORMAL_MULTIPLE;
    }

    public double bonusForProductsSold(int productsSold) {
        return bonusMultiplier(productsSold) * productsSold;
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double salary = (BASE_SALARY * salaryMultiplier(daysSkipped)) + bonusForProductsSold(productsSold);
        return (salary > MAX_SALARY) ? MAX_SALARY : salary;
    }
}