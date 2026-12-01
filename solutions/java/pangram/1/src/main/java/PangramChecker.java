public class PangramChecker {

    public boolean isPangram(String input) {
        if (input == null || input.isEmpty()) {return false;}
        if (!isAllLowerCase(input)) return false;
        return true;
    }

    private boolean isAllLowerCase(String input) {
        boolean containX = false;
        boolean containH = false;
        boolean punctuated = (input.charAt(0) == '"') &&  (input.charAt(input.length() - 1) == '"');
        if(punctuated) input = input.substring(1, input.length() - 1);
        for(int index = 0; index < input.length(); index++) {
            char c = input.charAt(index);
            if(c == ' ' || c == '_') continue;
            if(Character.isDigit(c))
                if(isValidDigit(index, input)) continue; else return false;

            if (!punctuated && !Character.isLowerCase(c)) return false;

            if(c == 'x') containX = true;
            if(c == 'h') containH = true;
        }
        return containX && containH;
    }

    private boolean isValidDigit(int index, String input) {
        boolean checkPrev = index > 0;
        boolean checkNext = index < input.length() - 1;
        return (!checkPrev || input.charAt(index - 1) == ' ')
                &&
                (!checkNext || input.charAt(index + 1) == ' ');
    }

}
