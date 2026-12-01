import java.util.Locale;

public class GameMaster {

    public String describe(Character character) {
        return "You're a level " + character.getLevel()
                + " " + character.getCharacterClass()
                + " with " + character.getHitPoints()
                + " hit points.";
    }

    public String describe(Destination destination) {
        return "You've arrived at " + destination.getName()
                + ", which has " + destination.getInhabitants()
                + " inhabitants.";
    }

    public String describe(TravelMethod travelMethod) {
        String preposition = switch (travelMethod) {
            case WALKING -> "by";
            case HORSEBACK -> "on";
        };

        return "You're traveling to your destination "
                + preposition + " "
                + travelMethod.name().toLowerCase(Locale.ROOT)
                + ".";
    }

    public String describe(
            Character character,
            Destination destination,
            TravelMethod travelMethod
    ) {
        return describe(character)
                + " " + describe(travelMethod)
                + " " + describe(destination);
    }

    public String describe(Character character, Destination destination) {
        return describe(character, destination, TravelMethod.WALKING);
    }
}