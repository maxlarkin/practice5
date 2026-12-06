package task1;

public class BubbleSorter extends Sorter {
    @Override
    public String name() {
        return "Пузырьковая сортировка";
    }

    @Override
    public int[] sort(int[] values) {
        int[] result = values.clone();
        for (int end = result.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (result[i] > result[i + 1]) {
                    int temporary = result[i];
                    result[i] = result[i + 1];
                    result[i + 1] = temporary;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return result;
    }
}
