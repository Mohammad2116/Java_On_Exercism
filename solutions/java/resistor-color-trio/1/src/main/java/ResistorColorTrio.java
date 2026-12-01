import java.util.Map;

class ResistorColorTrio {
    private final Map<String, Integer> resistorColorMap;
    ResistorColorTrio() {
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

    String label(String[] colors) {
        long ohm = (resistorColorMap.get(colors[0]) * 10L) + (resistorColorMap.get(colors[1]));
        String label = "";
        switch(colors[2]){
            case "black":   label = "ohms";     break;
            case "brown":   label = "ohms";     ohm *= 10;  break;
            case "yellow":  label = "kiloohms"; ohm *= 10;  break;
            case "orange":  label = "kiloohms"; break;
            case "red":     label = "kiloohms"; ohm /= 10; break;
            case "violet":
            case "blue":
            case "green":   label = "megaohms"; break;
            case "white":
            case "grey":    label = "gigaohms"; break;
        }
        return ohm + " " + label;
    }
}
