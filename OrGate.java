
public class OrGate extends Gate {

    public OrGate(String name) {
        super(name);
    }

    @Override
    public boolean evaluate() {
        // OR gate: output is true if ANY input is true
        for (Gate input : inputs) {
            if (input.evaluate()) {
                output = true;
                return true;
            }
        }
        output = false;
        return false;
    }
}

