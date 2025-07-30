public class Main {
    public static void main(String[] args) {
        // Create input nodes
        InputNode inputA = new InputNode("A", true);
        InputNode inputB = new InputNode("B", false);

        // Create an AND gate and connect inputs
        AndGate andGate = new AndGate("AND1");
        andGate.addInput(inputA);
        andGate.addInput(inputB);

        // Create an OR gate and connect inputs
        OrGate orGate = new OrGate("OR1");
        orGate.addInput(inputA);
        orGate.addInput(inputB);

        // Create a NOT gate for inputA
        NotGate notGate = new NotGate("NOT1");
        notGate.addInput(inputA);

        // XOR gate combining OR and NOT
        XorGate xorGate = new XorGate("XOR1");
        xorGate.addInput(orGate);
        xorGate.addInput(notGate);

        // Create output node connected to XOR gate
        OutputNode output = new OutputNode("OUT");
        output.addInput(xorGate);

        // Evaluate and print the output
        boolean result = output.evaluate();
        System.out.println("Final Output: " + result);
    }
}
