public class LogLevels {

    public static String message(String logLine) {
        int bodyStart = logLine.indexOf(":") + 1;
        return logLine.substring(bodyStart).trim();
    }

    public static String logLevel(String logLine) {
        int typeEnd = logLine.indexOf("]");
        return logLine.substring(1, typeEnd).toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }
}