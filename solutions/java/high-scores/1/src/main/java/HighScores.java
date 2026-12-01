import java.util.*;

class HighScores {
    List<Integer> scores = new ArrayList<>();

    public HighScores(List<Integer> highScores) {
        scores.addAll(highScores);
    }

    List<Integer> scores() {
        return scores;
    }

    Integer latest() {
        return scores.getLast();
    }

    Integer personalBest() {
        return scores.stream().max(Integer::compare).get();
    }

    List<Integer> personalTopThree() {
        return scores
                .stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
    }

}
