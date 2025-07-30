public class XorGate extends Gate {

    public XorGate(String name) {
        super(name);
    }

    @Override
    public boolean evaluate() {
        // XOR gate: output is true if an odd number of inputs are true
        int trueCount = 0;
        for (Gate input : inputs) {
            if (input.evaluate()) {
                trueCount++;
            }
        }
        output = (trueCount % 2 == 1);
        return output;
    }
}
