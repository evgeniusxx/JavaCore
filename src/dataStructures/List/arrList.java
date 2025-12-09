package dataStructures.List;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class arrList {
    public static void main(String[] args) {
        // Под капотом у него обычный Array, а при переполнении создается новый массив
        // быстрый доступ по индексу, но медленные вставки в середину из-за сдвига элементов
        // сохраняет порядок вставки, не отсортирован
        List<String> arr = new ArrayList<>();

        // добавление элементов в конец
        arr.add("i"); // O(1)
        arr.add("learn");
        arr.add("java");
        // добавление в середину со сдвигом остальных вправо
        arr.add(3, "so much"); // O(n)
        // замена элемента по индексу
        arr.set(1, "love"); // O(1)
        // получения элемента по индексу
        arr.get(2); // O(1)
        // проверка содержится ли элемент в списке 
        arr.contains("c#"); // O(n)
        // получение индексов первого и последнего элемента(при наличии дубликатов)
        arr.indexOf("java");
        arr.lastIndexOf("java");
        // получение размера списка
        arr.size(); // O(1)
        // проверить пустой ли список
        arr.isEmpty(); // O(1)
        // преобразует список в массив
        arr.toArray(new String[0]);
        // перебор элементов
        arr.forEach(System.out::println);
        // сортировка списка по условию
        arr.sort((a, b) -> b.length() - a.length()); // [love, java, i]
        arr.sort(Comparator.naturalOrder()); // [i, java, love]
        // создает новый список на основе subList
        arr.subList(0, 2); // [i, java]
        // удаление элемента по индексу или значению
        arr.remove("so much"); // O(1) если последний элемент и O(n) если из середины со сдвигом
        // очищение всего списка
        arr.clear(); // []
    }
}


