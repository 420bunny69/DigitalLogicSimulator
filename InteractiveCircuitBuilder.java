import java.util.*;

public class InteractiveCircuitBuilder {
    static Map<String, Gate> gateMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Digital Logic Simulator: Multi-Level Builder ===");

        while (true) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Add Input Node");
            System.out.println("2. Add Logic Gate (AND, OR, NOT, XOR)");
            System.out.println("3. Connect Gates");
            System.out.println("4. Set Input Value");
            System.out.println("5. Simulate Output");
            System.out.println("6. Exit");

            System.out.print("Your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addInput();
                case 2 -> addGate();
                case 3 -> connectGates();
                case 4 -> setInputValue();
                case 5 -> simulateOutput();
                case 6 -> {
                    System.out.println("Exiting... 👋");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    static void addInput() {
        System.out.print("Enter input name (e.g., A): ");
        String name = sc.nextLine();
        System.out.print("Enter initial value (true/false): ");
        boolean value = sc.nextBoolean();
        sc.nextLine();

        gateMap.put(name, new InputNode(name, value));
        System.out.println("Input '" + name + "' added.");
    }

    static void addGate() {
        System.out.print("Enter gate type (AND, OR, NOT, XOR, OUTPUT): ");
        String type = sc.nextLine().toUpperCase();
        System.out.print("Enter gate name: ");
        String name = sc.nextLine();

        Gate gate = switch (type) {
            case "AND" -> new AndGate(name);
            case "OR" -> new OrGate(name);
            case "NOT" -> new NotGate(name);
            case "XOR" -> new XorGate(name);
            case "OUTPUT" -> new OutputNode(name);
            default -> null;
        };

        if (gate != null) {
            gateMap.put(name, gate);
            System.out.println(type + " gate '" + name + "' added.");
        } else {
            System.out.println("Invalid gate type.");
        }
    }

    static void connectGates() {
        System.out.print("Enter destination gate name (e.g., AND1): ");
        String to = sc.nextLine();
        System.out.print("Enter source gate/input name to connect as input: ");
        String from = sc.nextLine();

        Gate dest = gateMap.get(to);
        Gate src = gateMap.get(from);

        if (dest == null || src == null) {
            System.out.println("One or both names not found.");
            return;
        }

        dest.addInput(src);
        System.out.println("Connected '" + from + "' to '" + to + "'");
    }

    static void setInputValue() {
        System.out.print("Enter input name: ");
        String name = sc.nextLine();
        Gate gate = gateMap.get(name);

        if (gate instanceof InputNode inputNode) {
            System.out.print("Enter new value (true/false): ");
            boolean value = sc.nextBoolean();
            sc.nextLine();
            inputNode.setValue(value);
            System.out.println("Value updated.");
        } else {
            System.out.println("That is not an input node.");
        }
    }

    static void simulateOutput() {
        System.out.print("Enter output node name: ");
        String name = sc.nextLine();
        Gate gate = gateMap.get(name);

        if (gate instanceof OutputNode output) {
            boolean result = output.evaluate();
            System.out.println("Output of '" + name + "': " + result);
        } else {
            System.out.println("Not a valid output node.");
        }
    }
}
