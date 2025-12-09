package generics.inheritance;

public class Triple<T1, T2, T3> extends Tuple<T1, T3> {

    private final T2 middle;

    public Triple(T1 left, T2 middle, T3 right) {
        super(left, right);
        this.middle = middle;
    }

    public T2 getMiddle() {
        return middle;
    }

    public static void main(String[] args) {
        Tuple<Long, Integer> tuple = new Tuple<>(12l, 15);
        System.out.println(tuple.getLeft());
        System.out.println(tuple.getRight());
        Triple<Character, Integer, String> tripple = new Triple<>('a', 5, "right");
        System.out.println(tripple.getMiddle());
    }
}
