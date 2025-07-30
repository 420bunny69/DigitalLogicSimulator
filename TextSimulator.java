import java.util.Scanner;

public class TextSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get input values
        System.out.print("Enter value for Input A (true/false): ");
        boolean aVal = sc.nextBoolean();
        System.out.print("Enter value for Input B (true/false): ");
        boolean bVal = sc.nextBoolean();

        // Optional third input for XOR or 3-input gates
        System.out.print("Enter value for Input C (true/false): ");
        boolean cVal = sc.nextBoolean();

        InputNode a = new InputNode("A", aVal);
        InputNode b = new InputNode("B", bVal);
        InputNode c = new InputNode("C", cVal);

        // Step 2: Choose gate type
        System.out.println("\nChoose gate to simulate:");
        System.out.println("1. AND");
        System.out.println("2. OR");
        System.out.println("3. NOT (applies to A only)");
        System.out.println("4. XOR");
        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();

        Gate selectedGate = null;

        switch (choice) {
            case 1:
                selectedGate = new AndGate("AND");
                selectedGate.addInput(a);
                selectedGate.addInput(b);
                selectedGate.addInput(c);
                break;
            case 2:
                selectedGate = new OrGate("OR");
                selectedGate.addInput(a);
                selectedGate.addInput(b);
                selectedGate.addInput(c);
                break;
            case 3:
                selectedGate = new NotGate("NOT");
                selectedGate.addInput(a);
                break;
            case 4:
                selectedGate = new XorGate("XOR");
                selectedGate.addInput(a);
                selectedGate.addInput(b);
                selectedGate.addInput(c);
                break;
            default:
                System.out.println("Invalid choice.");
                sc.close();
                return;
        }

        // Step 3: Connect to output and evaluate
        OutputNode output = new OutputNode("OUT");
        output.addInput(selectedGate);

        boolean result = output.evaluate();
        System.out.println("\nFinal Output from the gate: " + result);

        sc.close();
    }
}

