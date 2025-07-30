

import java.util.ArrayList;
import java.util.List;

public abstract class Gate {
    protected String name;                   // Unique name for each gate
    protected List<Gate> inputs;            // Input gates connected to this gate
    protected boolean output;               // Cached output after evaluation

    public Gate(String name) {
        this.name = name;
        this.inputs = new ArrayList<>();
    }

    // Add an input connection from another gate
    public void addInput(Gate input) {
        inputs.add(input);
    }

    // Abstract method each subclass must implement
    public abstract boolean evaluate();

    // Getters
    public String getName() {
        return name;
    }

    public boolean getOutput() {
        return output;
    }

    public List<Gate> getInputs() {
        return inputs;
    }
}
