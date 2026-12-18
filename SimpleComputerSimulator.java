
import java.util.Scanner;

public class SimpleComputerSimulator {

    // CPU Components
    static int[] registers = new int[4];
    static int[] memory = new int[16];

    static int PC = 0;
    static boolean zeroFlag = false;
    static boolean running = true;

    static Scanner scanner = new Scanner(System.in);

    // Assembly-style program
    static String[] program = {
        "INPUT R0",
        "LOAD R1, 10",
        "ADD R2, R0, R1",
        "STORE 5, R2",
        "LOADM R3, 5",
        "OUTPUT R3",
        "HALT"
    };

    // Check whether register is valid
    static int getRegister(String name) {
        name = name.toUpperCase();

        if (!name.matches("R[0-3]")) {
            throw new IllegalArgumentException(
                "Invalid register: " + name
            );
        }

        return Integer.parseInt(name.substring(1));
    }

    // Check whether memory address is valid
    static int getAddress(String value) {
        int address;

        try {
            address = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid memory address: " + value
            );
        }

        if (address < 0 || address >= memory.length) {
            throw new IllegalArgumentException(
                "Memory address out of range: " + address
            );
        }

        return address;
    }

    // Display CPU registers
    static void displayRegisters() {
        System.out.println("\n--- CPU REGISTERS ---");

        for (int i = 0; i < registers.length; i++) {
            System.out.println("R" + i + " = " + registers[i]);
        }

        System.out.println("Program Counter (PC) = " + PC);
        System.out.println("Zero Flag = " + zeroFlag);
    }

    // Display memory
    static void displayMemory() {
        System.out.println("\n--- MEMORY ---");

        for (int i = 0; i < memory.length; i++) {
            System.out.println(
                "Memory[" + i + "] = " + memory[i]
            );
        }
    }

    // Execute one instruction
    static void executeInstruction(String instruction) {

        String[] parts = instruction.toUpperCase()
                                    .trim()
                                    .split("[,\\s]+");

        String operation = parts[0];

        switch (operation) {

            // LOAD R1, 10
            case "LOAD":
                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Format: LOAD R1, value"
                    );
                }

                registers[getRegister(parts[1])] =
                    Integer.parseInt(parts[2]);
                break;

            // MOV R1, R2
            case "MOV":
                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Format: MOV R1, R2"
                    );
                }

                registers[getRegister(parts[1])] =
                    registers[getRegister(parts[2])];
                break;

            // LOADM R1, 5
            case "LOADM":
                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Format: LOADM R1, address"
                    );
                }

                registers[getRegister(parts[1])] =
                    memory[getAddress(parts[2])];
                break;

            // STORE 5, R1
            case "STORE":
                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Format: STORE address, R1"
                    );
                }

                memory[getAddress(parts[1])] =
                    registers[getRegister(parts[2])];
                break;

            // ADD R3, R1, R2
            case "ADD":
                if (parts.length != 4) {
                    throw new IllegalArgumentException(
                        "Format: ADD R3, R1, R2"
                    );
                }

                registers[getRegister(parts[1])] =
                    registers[getRegister(parts[2])] +
                    registers[getRegister(parts[3])];
                break;

            // SUB R3, R1, R2
            case "SUB":
                if (parts.length != 4) {
                    throw new IllegalArgumentException(
                        "Format: SUB R3, R1, R2"
                    );
                }

                registers[getRegister(parts[1])] =
                    registers[getRegister(parts[2])] -
                    registers[getRegister(parts[3])];
                break;

            // AND R3, R1, R2
            case "AND":
                if (parts.length != 4) {
                    throw new IllegalArgumentException(
                        "Format: AND R3, R1, R2"
                    );
                }

                registers[getRegister(parts[1])] =
                    registers[getRegister(parts[2])] &
                    registers[getRegister(parts[3])];
                break;

            // CMP R1, R2
            case "CMP":
                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Format: CMP R1, R2"
                    );
                }

                zeroFlag =
                    registers[getRegister(parts[1])] ==
                    registers[getRegister(parts[2])];
                break;

            // INPUT R1
            case "INPUT":
                if (parts.length != 2) {
                    throw new IllegalArgumentException(
                        "Format: INPUT R1"
                    );
                }

                System.out.print("Enter a number: ");

                if (!scanner.hasNextInt()) {
                    throw new IllegalArgumentException(
                        "Input must be an integer."
                    );
                }

                registers[getRegister(parts[1])] =
                    scanner.nextInt();
                break;

            // OUTPUT R1
            case "OUTPUT":
                if (parts.length != 2) {
                    throw new IllegalArgumentException(
                        "Format: OUTPUT R1"
                    );
                }

                System.out.println(
                    "Output: " +
                    registers[getRegister(parts[1])]
                );
                break;

            // HALT
            case "HALT":
                running = false;
                System.out.println(
                    "HALT: Program terminated."
                );
                break;

            default:
                throw new IllegalArgumentException(
                    "Unknown instruction: " + operation
                );
        }
    }

    // Main CPU execution cycle
    static void runProgram() {

        System.out.println("\n=== SIMPLE COMPUTER SIMULATOR ===");

        while (running && PC < program.length) {

            String instruction = program[PC];

            System.out.println(
                "\nPC = " + PC +
                " | Executing: " + instruction
            );

            // Move to next instruction
            PC++;

            try {
                executeInstruction(instruction);

            } catch (Exception e) {
                System.out.println(
                    "ERROR: " + e.getMessage()
                );

                running = false;
            }
        }

        System.out.println("\n=== EXECUTION FINISHED ===");

        displayRegisters();
        displayMemory();
    }

    public static void main(String[] args) {

        runProgram();

        scanner.close();
    }
}
