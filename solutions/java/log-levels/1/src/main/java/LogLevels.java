import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogLevels {
    private static final Pattern MESSAGE_PATTERN =
            Pattern.compile("^\\[(?<type>\\w+)]:(?<body>.+)$", Pattern.DOTALL);
    
    public static String message(String logLine) {
        return parseMessage(logLine).body();
    }

    public static String logLevel(String logLine) {
        return parseMessage(logLine).type();
    }

    public static String reformat(String logLine) {
        var message = parseMessage(logLine);
        return  String.format("%s (%s)", message.body(), message.type());
    }

    private static Message parseMessage(String logLine){
        Matcher matcher = MESSAGE_PATTERN.matcher(logLine);
        if(matcher.matches()){
            return new Message(
                    matcher.group("type").toLowerCase(),
                    matcher.group("body").trim());
        }
        throw new IllegalArgumentException("Invalid message format");
    }
}

record Message(
        String type,
        String body
){}