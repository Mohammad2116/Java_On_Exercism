class CustomCheckedException extends Exception {
    private String message;

    CustomCheckedException() {
        message = "CustomCheckedException";
    }

    CustomCheckedException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
