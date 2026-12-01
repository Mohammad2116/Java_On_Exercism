public final class ProductionRemoteControlCar implements RemoteControlCar, Comparable<ProductionRemoteControlCar> {
    private static final int MOVEMENT_PER_DRIVE = 10;

    private int movement;
    private int numberOfVictories;

    @Override
    public void drive() {
        movement += MOVEMENT_PER_DRIVE;
    }

    @Override
    public int getDistanceTravelled() {
        return movement;
    }

    public int getNumberOfVictories() {
        return numberOfVictories;
    }

    public void setNumberOfVictories(int numberOfVictories) {
        this.numberOfVictories = numberOfVictories;
    }

	@Override
	public int compareTo(ProductionRemoteControlCar other) {
		return Integer.compare(other.numberOfVictories, this.numberOfVictories);
	}
}
