import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class KindergartenGarden {
    private static final List<String> STUDENTS = List.of(
            "Alice", "Bob", "Charlie", "David", "Eve", "Fred", "Ginny",
            "Harriet", "Ileana", "Joseph", "Kincaid", "Larry");

    private final Map<String, StudentCups> gardenMap = new HashMap<>();

    KindergartenGarden(String garden) {
        String[] rows = garden.split("\\n", -1);
        String gardenRow1 = rows[0];
        String gardenRow2 = rows[1];

        for (int i = 0; i < gardenRow1.length(); i += 2) {
            String student = STUDENTS.get(i / 2);
            gardenMap.put(student, new StudentCups(List.of(
                    Plant.getPlant(gardenRow1.charAt(i)),
                    Plant.getPlant(gardenRow1.charAt(i + 1)),
                    Plant.getPlant(gardenRow2.charAt(i)),
                    Plant.getPlant(gardenRow2.charAt(i + 1))
            )));
        }
    }

    List<Plant> getPlantsOfStudent(String student) {
        return gardenMap.get(student).cups();
    }
}


record StudentCups(List<Plant> cups) {
    public StudentCups() {
        this(new ArrayList<>());
    }
}
