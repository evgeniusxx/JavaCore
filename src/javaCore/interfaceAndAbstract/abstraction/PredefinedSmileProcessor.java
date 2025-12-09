package javaCore.interfaceAndAbstract.abstraction;

public class PredefinedSmileProcessor extends AbstractSmileProcessor {
    @Override
    protected String readString() {
        return "ggqeg:)fasfj54j:)):):(:)";
    }

    public static void main(String[] args) {
        final PredefinedSmileProcessor predefinedSmileProcessor = new PredefinedSmileProcessor();
        predefinedSmileProcessor.process();
    }
}
