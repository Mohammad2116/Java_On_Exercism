public final class JedliksToyCar {

    private static final int METERS_PER_DRIVE = 20;
    private static final int MAX_BATTERY_PERCENTAGE = 100;
    private static final int BATTERY_DRAIN_PER_DRIVE = 1;

    private int drivenMeters;
    private int batteryPercentage;

    public JedliksToyCar() {
        this.drivenMeters = 0;
        this.batteryPercentage = MAX_BATTERY_PERCENTAGE;
    }

    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public void drive() {
        if (hasBattery()) {
            drivenMeters += METERS_PER_DRIVE;
            batteryPercentage -= BATTERY_DRAIN_PER_DRIVE;
        }
    }

    public boolean hasBattery() {
        return batteryPercentage > 0;
    }

    public String distanceDisplay() {
        return "Driven %d meters".formatted(drivenMeters);
    }

    public String batteryDisplay() {
        return hasBattery()
            ? "Battery at %d%%".formatted(batteryPercentage)
            : "Battery empty";
    }
}