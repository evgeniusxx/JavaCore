package javaCore.nestedInnerAnonymous.nested;

public class Usage {
    public static void main(String[] args) {
        Human human = new Human();
        human.relations = new Human.Relations("Женя");
        
        System.out.println(human.relations.getName());
    }
}
