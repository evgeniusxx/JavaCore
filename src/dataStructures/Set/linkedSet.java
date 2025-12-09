package dataStructures.Set;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class linkedSet {
    public static void main(String[] args) {
        // Упорядоченная версия HashSet(сохранен порядок вставки элементов), так же основан на HashMap
        // поддерживает двусвязный список для всех элементов, поиск/вставка — O(1)
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(2); // O(1), но может вырасти до O(n)
        set.addAll(Arrays.asList(1, 23, 4, 5, 5, 6, 7617));
        System.out.println(set); // [2, 1, 23, 4, 5, 6, 7617]
    }
}
