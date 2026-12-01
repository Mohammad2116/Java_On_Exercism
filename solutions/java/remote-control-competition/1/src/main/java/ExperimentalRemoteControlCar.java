public final class ExperimentalRemoteControlCar implements RemoteControlCar {
    private static final int MOVEMENT_PER_DRIVE = 20;

    private int movement;

    @Override
    public void drive() {
        movement += MOVEMENT_PER_DRIVE;
    }

	@Override
    public int getDistanceTravelled() {
        return movement;
    }
}
