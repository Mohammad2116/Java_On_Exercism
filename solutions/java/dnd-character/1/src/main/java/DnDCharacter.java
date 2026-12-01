import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

enum Abilities {
    STRENGTH,
    DEXTERITY,
    CONSTITUTION,
    INTELLIGENCE,
    WISDOM,
    CHARISMA,
}


class DnDCharacter {
    private final Map<Abilities, Integer> abilities = new HashMap<>();

    DnDCharacter() {
        for (Abilities ability : Abilities.values())
            abilities.put(ability, ability(rollDice()));
    }

    int ability(List<Integer> scores) {
        int min = 6;
        int sum = 0;
        for (Integer score : scores) {
            if (score < min) min = score;
            sum += score;
        }
        int result = sum - min;
        return (result < 2) ? 2 : Math.min(result, 19);
    }

    List<Integer> rollDice() {
        Random random = new Random();
        return IntStream.range(0, 4)
                .mapToObj(i -> random.nextInt(1, 7))
                .collect(Collectors.toList());
    }

    int modifier(int input) {
        return (int)Math.floor((double) (input - 10) / 2);
    }

    int getStrength() {
        return abilities.get(Abilities.STRENGTH);
    }

    int getDexterity() {
        return abilities.get(Abilities.DEXTERITY);
    }

    int getConstitution() {
        return  abilities.get(Abilities.CONSTITUTION);
    }

    int getIntelligence() {
        return abilities.get(Abilities.INTELLIGENCE);
    }

    int getWisdom() {
        return abilities.get(Abilities.WISDOM);
    }

    int getCharisma() {
        return abilities.get(Abilities.CHARISMA);
    }

    int getHitpoints() {
        return 10 + modifier(getConstitution());
    }
}
