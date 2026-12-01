class CalculatorConundrum {
    private static final List<String> OPERATIONS = List.of("+", "-", "*", "/");

    public String calculate(int operand1, int operand2, String operation) {
        if(operation != null && isValidOperation(operation)) {
            int result = switch (operation) {
                case "+" -> operand1 + operand2;
                case "-" -> operand1 - operand2;
                case "*" -> operand1 * operand2;
                case "/" -> {
                    if (operand2 == 0) {
                        throw new IllegalOperationException("Division by zero is not allowed");
                    }
                    yield operand1 / operand2;
                }
                default -> throw new IllegalOperationException("Invalid operation: " + operation);
            };
            return String.valueOf(result);
        }
        else  {
            throw new IllegalOperationException("Invalid operation: " + operation);
        }
    }

    private boolean isValidOperation(String operation) {
        return OPERATIONS.contains(operation);
    }
}
