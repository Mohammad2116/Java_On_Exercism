import java.util.Map;

class SpaceAge {
    private static final Map<String, Double> YEAR_MULTIPLAYER = Map.ofEntries(
        Map.entry("Mercury",	0.2408467),
        Map.entry("Venus",	0.61519726),
        Map.entry("Earth",	1.0),
        Map.entry("Mars",	1.8808158),
        Map.entry("Jupiter",	11.862615),
        Map.entry("Saturn",	29.447498),
        Map.entry("Uranus",	84.016846),
        Map.entry("Neptune",	164.79132)
    );
    private static final Long SECONDS_PER_YEAR_ON_EARTH = 31_557_600L;
    private double seconds;

    SpaceAge(double seconds) {
        this.seconds = seconds;
    }

    double getSeconds() {
        return seconds;
    }

    double onEarth() {
        return yearsOn("Earth");
    }

    double onMercury() {
        return yearsOn("Mercury");
    }

    double onVenus() {
        return yearsOn("Venus");
    }

    double onMars() {
        return yearsOn("Mars");
    }

    double onJupiter() {
        return yearsOn("Jupiter");
    }

    double onSaturn() {
        return yearsOn("Saturn");
    }

    double onUranus() {
        return yearsOn("Uranus");
    }

    double onNeptune() {
        return yearsOn("Neptune");
    }

    private double yearsOn(final String planet) {
        return (seconds / YEAR_MULTIPLAYER.get(planet) / SECONDS_PER_YEAR_ON_EARTH);
    }
}
