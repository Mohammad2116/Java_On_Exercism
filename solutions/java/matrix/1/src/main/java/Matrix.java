import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

class Matrix {
    List<List<Integer>> matrix = new ArrayList<>();

    Matrix(String matrixAsString) {
        String[] rows = matrixAsString.split("\\n");
        for (String row : rows) {
            String[] columns = row.split(" ");
            List<Integer> list = new ArrayList<>();
            for (String column : columns) {
                list.add(Integer.parseInt(column));
            }
            matrix.add(list);
        }
    }

    int[] getRow(int rowNumber) {
        return matrix.get(rowNumber - 1).stream().mapToInt(Integer::intValue).toArray();
    }

    int[] getColumn(int columnNumber) {
        return matrix.stream().mapToInt(x -> x.get(columnNumber - 1)).toArray();
    }
}
