public class CarsAssemble {
    private static final int MIN_SPEED = 0;
    private static final int MAX_SPEED = 10;
    private static final int PRODUCT_PER_HOUR_INDEX = 221;

    private double successRate(int speed){
        return switch (speed){
            case 1,2,3,4 -> 1.0;
            case 5,6,7,8 -> 0.9;
            case 9 -> 0.8;
            case 10 -> 0.77;
            default -> 0;
        };
    }

    public double productionRatePerHour(int speed) {
        if (speed < MIN_SPEED || speed > MAX_SPEED) {
            throw new IllegalArgumentException("Speed must be between 0 and 10");
        }
        return speed * PRODUCT_PER_HOUR_INDEX * successRate(speed);
    }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed) / 60);
    }
}
