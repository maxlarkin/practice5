package task1;

public class SelectionSorter extends Sorter {
    @Override
    public String name() {
        return "Сортировка выбором";
    }

    @Override
    public int[] sort(int[] values) {
        int[] result = values.clone();
        for (int start = 0; start < result.length - 1; start++) {
            int minimum = start;
            for (int i = start + 1; i < result.length; i++) {
                if (result[i] < result[minimum]) {
                    minimum = i;
                }
            }
            int temporary = result[start];
            result[start] = result[minimum];
            result[minimum] = temporary;
        }
        return result;
    }
}
