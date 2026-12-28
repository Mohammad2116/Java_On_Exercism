import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class KillerSudokuHelper {

    List<List<Integer>> combinationsInCage(Integer cageSum, Integer cageSize, List<Integer> excludes) {
        return combinationsInCage(cageSum, cageSize).stream()
                .filter(combination -> Collections.disjoint(combination, excludes))
                .toList();
    }

    List<List<Integer>> combinationsInCage(Integer cageSum, Integer cageSize) {
        if (cageSize < 1 || cageSize > 9 || cageSum < 1) {
            return List.of();
        }

        List<List<Integer>> combinations = new ArrayList<>();
        findCombinations(cageSum, cageSize, 1, new ArrayList<>(), combinations);
        return combinations;
    }

    private void findCombinations(int remainingSum, int remainingSize, int nextDigit,
                                  List<Integer> current, List<List<Integer>> combinations) {
        if (remainingSize == 0) {
            if (remainingSum == 0) {
                combinations.add(List.copyOf(current));
            }
            return;
        }

        for (int digit = nextDigit; digit <= 9; digit++) {
            int slotsAfterThis = remainingSize - 1;
            int smallestPossible = slotsAfterThis * (digit + 1) + slotsAfterThis * (slotsAfterThis - 1) / 2;
            int largestPossible = slotsAfterThis * 9 - slotsAfterThis * (slotsAfterThis - 1) / 2;
            int nextSum = remainingSum - digit;
            if (nextSum < smallestPossible || nextSum > largestPossible) {
                continue;
            }

            current.add(digit);
            findCombinations(nextSum, slotsAfterThis, digit + 1, current, combinations);
            current.remove(current.size() - 1);
        }
    }
}
