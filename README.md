# 🧠 Digital Logic Simulator (CLI-Based)

A Java-based digital logic simulator that allows users to construct and evaluate multi-level combinational logic circuits through an interactive text interface — inspired by tools like Logisim and Cadence’s own EDA platforms.

---

## 🚀 Features

- 🟢 **Create Input Nodes**: Define named input nodes with true/false values.
- 🛠️ **Add Logic Gates**: Supports AND, OR, NOT, XOR, and OUTPUT nodes.
- 🔗 **Connect Components**: Wire gates and inputs together to build complex, multi-level circuits.
- 🧪 **Simulate Output**: Evaluate the output node recursively based on the logical structure.
- 🖥️ **Text-Based Interface**: No GUI required — everything works via an intuitive CLI menu.

---

## 📂 Project Structure

DigitalLogicSimulator/
├── Main.java # Sample static circuit
├── TextSimulator.java # Single-gate tester
├── MultiLevelCircuitDemo.java # Hardcoded multi-level test
├── InteractiveCircuitBuilder.java # 🧠 Main feature: interactive CLI simulator
├── Gate.java # Abstract base class
├── AndGate.java
├── OrGate.java
├── NotGate.java
├── XorGate.java
├── InputNode.java
├── OutputNode.java
└── README.md # You're reading it


---

## 🧑‍💻 How to Run

### 🛠 Compile:
```bash
javac *.java
java InteractiveCircuitBuilder
---

Sample CLI Flow
1. Add Input Node 'A' = true
2. Add Gate 'NOT1' of type NOT
3. Connect 'A' → 'NOT1'
4. Add Output Node 'OUT'
5. Connect 'NOT1' → 'OUT'
6. Simulate Output → OUT = false

🛠 Technologies Used
Java 17

Object-Oriented Design

Command-Line Interface (CLI)

Digital Logic Concepts



What I Learned
Built reusable gate architecture using inheritance

Simulated real-world digital logic systems using Java

Practiced clean code structure and abstraction

Got one step closer to understanding EDA design flows


Inspired By
Cadence Design Systems

Logisim

Digital Design courses
