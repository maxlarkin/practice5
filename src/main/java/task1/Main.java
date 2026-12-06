package task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] input = {5, -2, 9, 1, 5};

        List<Sorter> sorters = new ArrayList<>(List.of(
                new SelectionSorter(),
                new BubbleSorter()
        ));
        Collections.sort(sorters);

        System.out.println("Исходный массив: " + Arrays.toString(input));
        System.out.println("Сортировщики по названию:");
        for (Sorter sorter : sorters) {
            System.out.println(sorter.name() + ": " + Arrays.toString(sorter.sort(input)));
        }
    }
}
