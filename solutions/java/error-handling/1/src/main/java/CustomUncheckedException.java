class CustomUncheckedException extends RuntimeException {
    private String message;

    CustomUncheckedException() {
        message = "CustomUncheckedException";
    }

    CustomUncheckedException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
