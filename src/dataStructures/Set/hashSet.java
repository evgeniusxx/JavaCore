package dataStructures.Set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class hashSet {

    public static void main(String[] args) {
        // Основан на HashMap - элемент это ключ, а значение объект-заглушка, хранит уникальные элементы
        // порядок элементов рандомный, поиск/вставка — O(1)
        Set<Integer> set = new HashSet();

        // добавление отдельного элемента и создание сета из другой коллекции
        set.add(2); // O(1), но может вырасти до O(n)
        set.addAll(Arrays.asList(1, 23, 4, 5, 5, 6, 7617));
        // проверка есть ли элемент
        set.contains(2); // O(1), но может вырасти до O(n). Проверка по хэшу и equals()
        // удаление элемента
        set.remove(2); // O(1), но может вырасти до O(n)
        // возвращает размер сета
        set.size();
        // проверка пустой ли
        set.isEmpty();
        // очистка
        set.clear();
    }
}

