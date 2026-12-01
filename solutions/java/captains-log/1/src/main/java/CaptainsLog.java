import java.util.Random;

class CaptainsLog {

    private static final char[] PLANET_CLASSES = new char[]{'D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y'};

    private final Random random;

    CaptainsLog(Random random) {
        this.random = random;
    }

    char randomPlanetClass() {
        int index = random.nextInt(PLANET_CLASSES.length);
        return PLANET_CLASSES[index];
    }

    String randomShipRegistryNumber() {
        int shipRegistryNumber = random.nextInt(1000, 10000);
        return "NCC-" + shipRegistryNumber;
    }

    double randomStardate() {
        return random.nextDouble(41000.0, 42000.0);
    }
}
