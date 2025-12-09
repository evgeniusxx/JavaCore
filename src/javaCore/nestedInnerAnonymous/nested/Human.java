package javaCore.nestedInnerAnonymous.nested;

public class Human {
    public Relations relations;

    static public class Relations {
        String name;
        
        public Relations(String name) {
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
    }
}

