public class MultiLevelCircuitDemo {
    public static void main(String[] args) {
        // Inputs
        InputNode a = new InputNode("A", true);
        InputNode b = new InputNode("B", false);
        InputNode c = new InputNode("C", true);

        // Level 1: AND gate with A and B
        AndGate and1 = new AndGate("AND1");
        and1.addInput(a);
        and1.addInput(b);

        // Level 2: OR gate with output of AND1 and input C
        OrGate or1 = new OrGate("OR1");
        or1.addInput(and1);
        or1.addInput(c);

        // Final Output node connected to OR1
        OutputNode out = new OutputNode("OUT");
        out.addInput(or1);

        // Evaluate
        boolean result = out.evaluate();
        System.out.println("Final Output: " + result);  // Expected: true
    }
}

