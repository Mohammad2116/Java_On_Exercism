class BirdWatcher {
    private final int[] birdsPerDay;
    private static final int BUSY_DAY_THRESHOLD = 5;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return new int[] {0, 2, 5, 3, 7, 8, 4};
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length - 1]++;
    }

    public boolean hasDayWithoutBirds() {
        for (int birdCount : birdsPerDay) {
            if (birdCount == 0) {
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int count = 0;
        for (int index = 0; index < Math.min(numberOfDays, birdsPerDay.length); index++) {
            count += birdsPerDay[index];
        }
        return count;
    }

    public int getBusyDays() {
        int count = 0;
        for (int birdCount : birdsPerDay) {
            if (birdCount >= BUSY_DAY_THRESHOLD) {
                count++;
            }
        }
        return count;
    }
}
