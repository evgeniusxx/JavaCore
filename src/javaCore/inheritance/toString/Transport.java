package javaCore.inheritance.toString;


public abstract class Transport {
    static final String year = "3500 BC";

    public Transport() {}

    @Override // override из Object
    public String toString() {
        return "the transport was manufactured in " + year;
    }
}
