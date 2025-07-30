

public class AndGate extends Gate {

    public AndGate(String name) {
        super(name);
    }

    @Override
    public boolean evaluate() {
        // AND gate: output is true only if ALL inputs are true
        for (Gate input : inputs) {
            if (!input.evaluate()) {
                output = false;
                return false;
            }
        }
        output = true;
        return true;
    }
}
