import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAmount;

public class Gigasecond {
    private static final TemporalAmount gigaSecsDuration = Duration.ofSeconds(1_000_000_000L);
    private final LocalDateTime startDateTime;
    private final LocalDateTime endDateTime;

    public Gigasecond(LocalDate moment) {
        startDateTime = moment.atStartOfDay();
        endDateTime = startDateTime.plus(gigaSecsDuration);
    }

    public Gigasecond(LocalDateTime moment) {
        startDateTime = moment;
        endDateTime = startDateTime.plus(gigaSecsDuration);
    }

    public LocalDateTime getDateTime() {
        return endDateTime;
    }
}
