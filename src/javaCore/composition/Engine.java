package javaCore.composition;

public class Engine {
    String type;

    Engine(String type) {
        this.type = type;
    }

    void start() {
        System.out.printf("you start %s engine%n", this.type);
    }
}
