package dataStructures.Set;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class treeSet {
    public static void main(String[] args) {
        // Отсортирован - порядок определяется не вставкой, а сортировкой
        // использует структуру красно-черного дерева и гарантирует, что элементы будут в возрастающем порядке
        // под капотом это TreeMap с заглушкой на значениях
        Set<String> set1 = new TreeSet<>();
        set1.add("B");
        set1.add("C");
        set1.add("A");
        System.out.println(set1); // [A, B, C]

        Set<Integer> set2 = new TreeSet<>(Comparator.reverseOrder());
        set2.add(3);
        set2.add(1);
        set2.add(2);
        System.out.println(set2); // [3, 2, 1]
    }
}
