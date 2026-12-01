class ReverseString {

    String reverse(String inputString) {
        //return new StringBuilder(inputString).reverse().toString();
        StringBuilder sb = new StringBuilder();
        for(char c : inputString.toCharArray()) {
            sb.insert(0, c);
        }
        return sb.toString();
    }

}
