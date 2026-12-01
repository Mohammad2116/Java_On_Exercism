class RnaTranscription {

    String transcribe(String dnaStrand) {
        if (dnaStrand.isEmpty()) return "";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < dnaStrand.length(); i++) {
            result.append(transcribeChar(dnaStrand.charAt(i)));
        }
        return result.toString();
    }

    private char transcribeChar(char c) {
        return switch (c) {
            case 'C' -> 'G';
            case 'G' -> 'C';
            case 'T' -> 'A';
            case 'A' -> 'U';
            default -> throw new IllegalStateException("Unexpected value: " + c);
        };
    }

}
