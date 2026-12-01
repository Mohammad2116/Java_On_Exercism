class NeedForSpeed {
    private static final int MAX_BATTERY_LEVEL = 100;
    private static final int NITRO_SPEED = 50;
    private static final int NITRO_BATTERY_DRAIN = (int)(MAX_BATTERY_LEVEL * (4.0 / 100.0));
    
    private final int speed;
    private final int batteryDrain;
    private int batteryLevel;
    private int distanceMoved;
    
    NeedForSpeed(int speed, int batteryDrain) {
        if(speed <= 0 || batteryDrain <= 0)
            throw new IllegalArgumentException("speed and batteryDrain must be positive");
        this.speed = speed;
        this.batteryDrain = batteryDrain;
        this.batteryLevel = MAX_BATTERY_LEVEL;
    }

    public boolean batteryDrained() {
        return batteryLevel < batteryDrain;
    }

    public int distanceDriven() {
        return distanceMoved;
    }

    public void drive() {
        if(batteryLevel >= batteryDrain){
            distanceMoved += speed;
            batteryLevel -= batteryDrain;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(NITRO_SPEED, NITRO_BATTERY_DRAIN);
    }

    public int getMaxDistanceCanMove(){
        return (batteryLevel / batteryDrain) * speed;
    }
}

class RaceTrack {
    private final int distance;
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        return car.getMaxDistanceCanMove() >= distance;
    }
}
