package dataStructures.Queues;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class priorityQ {
    public static void main(String[] args) {
        // Элементы отсортированы по приоритету и не уникальны
        Queue<Integer> pq = new PriorityQueue<>();
        pq.add(3);
        pq.add(1);
        pq.add(2);
        pq.add(2);
        System.out.println(pq); // [1, 2, 2, 3]

        Queue<Integer> pq1 = new PriorityQueue<>(Comparator.reverseOrder());
        pq1.add(3);
        pq1.add(1);
        pq1.add(2);
        pq1.add(2);
        System.out.println(pq1); // [3, 2, 2, 1]
    }
}
