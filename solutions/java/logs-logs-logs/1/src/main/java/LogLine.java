public final class LogLine {
    private final LogLevel logLevel;
    private final String message;

    public LogLine(String logLine) {
        int closingBracket = logLine.indexOf(']');
        int separator = logLine.indexOf(':', closingBracket);

        logLevel = parseLogLevel(logLine.substring(1, closingBracket));
        message = logLine.substring(separator + 1).stripLeading();
    }

    private static LogLevel parseLogLevel(String abbreviation) {
        return switch (abbreviation) {
            case "TRC" -> LogLevel.TRACE;
            case "DBG" -> LogLevel.DEBUG;
            case "INF" -> LogLevel.INFO;
            case "WRN" -> LogLevel.WARNING;
            case "ERR" -> LogLevel.ERROR;
            case "FTL" -> LogLevel.FATAL;
            default -> LogLevel.UNKNOWN;
        };
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public String getOutputForShortLog() {
        int severity = switch (logLevel) {
            case UNKNOWN -> 0;
            case TRACE -> 1;
            case DEBUG -> 2;
            case INFO -> 4;
            case WARNING -> 5;
            case ERROR -> 6;
            case FATAL -> 42;
        };

        return severity + ":" + message;
    }

}
