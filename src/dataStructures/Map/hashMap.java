package dataStructures.Map;

import java.util.HashMap;
import java.util.Map;

public class hashMap {
    public static void main(String[] args) {
        // Быстрый доступ к элементам по ключу O(1)
        // Не сохраняет порядок добавления, элементы не отсортированы
        Map<String, Integer> map = new HashMap<>();

        /* Основные методы */

        // Добавляет новую пару k,v: O(1)
        map.put("name1", 25);
        map.put("name2", 26);
        map.put("name3", 27);
        // Получить значение по ключу: O(1)
        map.get("name1"); // 25
        map.get("name100"); // null
        // удалить пару по ключу
        map.remove("name3");
        // проверяет есть ли ключ: O(1)
        map.containsKey("name3"); // false
        // проверяет есть ли значение: O(n)
        map.containsValue(25); // true
        // возвращает количество элементов: O(1)
        map.size();
        // проверяет пустая ли мапа: O(1)
        map.isEmpty(); // false

        /* Методы для итераций */

        // возвращает Set<K> всех ключей: O(1)
        map.keySet(); // [name2, name1]
        // возвращает Collection<V> всех значений: O(1)
        map.values(); // [26, 25]
        // возвращает Set<K, V> всех пар: O(1)
        map.entrySet(); // [name2=26, name1=25]

        /* Методы с логикой */
        
        // добавляет пару только если такого ключа нет: O(1)
        map.putIfAbsent("name1", 30); // не добавится
        // возвращает значение ключа, либо дефолтное значение, если ключа нет: O(1)
        map.getOrDefault("name4", 0); // 0
        // заменяет значение если ключ существует: O(1)
        map.replace("name1", 50);
        // объединение значение: O(1)
        map.merge("name1", 5, Integer::sum); // значение name1 + 5
        for(var entry : map.entrySet()) {
            System.out.println(entry);
        }
        // очистить мапу: O(n)
        map.clear();
    }
}
