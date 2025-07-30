public class InputNode extends Gate {
    private boolean value;

    public InputNode(String name, boolean value) {
        super(name);
        this.value = value;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    @Override
    public boolean evaluate() {
        output = value;
        return value;
    }
}

