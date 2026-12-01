import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

class FrontDesk {

    public LocalDate membershipEnd(LocalDate start, int months) {
        if(months < 0) throw new IllegalArgumentException("Months cannot be negative");

        Period subscriptionPeriod = Period.ofMonths(months);
        return start.plusMonths(subscriptionPeriod.getMonths());
    }

    public Period membershipLength(LocalDate start, LocalDate end) {
        return Period.between(start, end);
    }

    public long daysLeft(LocalDate today, LocalDate end) {
        return Math.max(0L, ChronoUnit.DAYS.between(today, end));
    }

    public Duration visitDuration(LocalDateTime checkIn, LocalDateTime checkOut) {
        return Duration.between(checkIn, checkOut);
    }

    public String formatVisit(Duration visit) {
        int minutes = (int) (visit.getSeconds() / 60);
        return String.format("%dh %02dm", minutes / 60, minutes % 60);
    }
}
