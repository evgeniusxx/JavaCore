package javaCore.methods;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.Arrays;

public class ArrayMethods {

    // способы инициализации массивов:
    private static int[] way1 = {1, 2, 3, 4, 5};
    private static int[] way2 = new int[3]; // нужно отдельно заполнять 3мя элементами через way2.add()
    private static int[] way3 = IntStream.of(1, 2, 3, 4).toArray();
    private static int[] way4 = IntStream.range(1, 5).toArray(); // [1, 2, 3, 4]
    private static String[] arr = Stream.of("apple", "orange", "banana", "coconut").toArray(String[]::new);
    
    public static void main(String[] args) {
        // dual-pivot(для примитивов) - O(n log n), не стабилен и timsort(для объектов) O(n log n) или O(n)
        Arrays.sort(arr);

        // для отображения массива, а не ячейки в памяти
        Arrays.toString(arr);

        // копирование всего массива
        String[] copy = Arrays.copyOf(arr, arr.length);
        System.out.println(Arrays.equals(arr, copy)); // true

        // копирование части массива
        String[] sub = Arrays.copyOfRange(arr, 1, 3); // [banana, coconut]
        System.out.println(Arrays.toString(sub));

        // заполнение массива значениями
        Arrays.fill(way2, 5); // [5,5,5]

        // Превращение массива в список
        List<String> list = Arrays.asList(arr);
        System.out.println(list);

        // Суммирование. Лучше использовать еще IntStream.of()
        int sum = Arrays.stream(way2).sum();
        System.out.println(sum); // 15
    }
}
