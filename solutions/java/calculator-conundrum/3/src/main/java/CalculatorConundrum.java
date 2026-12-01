import java.util.List;

class CalculatorConundrum {
    private static final List<String> VALID_OPERATIONS = List.of("+", "-", "*", "/");

    public String calculate(int operand1, int operand2, String operation) {
        if(operation != null && isValidOperation(operation)) {
            int result = switch (operation) {
                case "+" -> operand1 + operand2;
                case "-" -> operand1 - operand2;
                case "*" -> operand1 * operand2;
                case "/" -> {
                    if (operand2 == 0) {
                        throw new IllegalOperationException("Division by zero is not allowed", new ArithmeticException("Division by zero"));
                    }
                    yield operand1 / operand2;
                }
                default -> throw new IllegalOperationException("Operation '" + operation + "' does not exist");
            };
            return String.format("%d %s %d = %d", operand1, operation, operand2, result);
        }
        else  {
            if (operation == null) {
                throw new IllegalArgumentException("Operation cannot be null");
            }
            if (operation.isEmpty()) {
                throw new IllegalArgumentException("Operation cannot be empty");
            }
            throw new IllegalOperationException("Operation '" + operation + "' does not exist");
        }
    }

    private boolean isValidOperation(String operation) {
        return VALID_OPERATIONS.contains(operation);
    }
}
