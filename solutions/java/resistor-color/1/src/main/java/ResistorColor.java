import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ResistorColor {
    private final Map<String, Integer> resistorColorMap;

    ResistorColor() {
        resistorColorMap = Map.of(
                "black", 0,
                "brown", 1,
                "red", 2,
                "orange", 3,
                "yellow", 4,
                "green", 5,
                "blue", 6,
                "violet", 7,
                "grey", 8,
                "white", 9
        );
    }

    int colorCode(String color) {
        return  resistorColorMap.get(color);
    }

    String[] colors() {
        return resistorColorMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .toArray(String[]::new);
    }
}
