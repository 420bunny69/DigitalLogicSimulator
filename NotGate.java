public class NotGate extends Gate {

    public NotGate(String name) {
        super(name);
    }

    @Override
    public boolean evaluate() {
        // NOT gate: only one input allowed
        if (inputs.size() != 1) {
            throw new IllegalStateException("NOT gate requires exactly one input.");
        }
        output = !inputs.get(0).evaluate();
        return output;
    }
}
