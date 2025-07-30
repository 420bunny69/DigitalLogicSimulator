public class OutputNode extends Gate {

    public OutputNode(String name) {
        super(name);
    }

    @Override
    public boolean evaluate() {
        if (inputs.size() != 1) {
            throw new IllegalStateException("Output node requires exactly one input.");
        }
        output = inputs.get(0).evaluate();
        return output;
    }
}
