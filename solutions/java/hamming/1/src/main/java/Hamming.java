public class Hamming {
    private final int distance;

    public Hamming(String leftStrand, String rightStrand) {
        if(leftStrand.length() != rightStrand.length()) throw new IllegalArgumentException("strands must be of equal length");

        int distance = 0;
        for(int i = 0; i < leftStrand.length(); i++)
            if(leftStrand.charAt(i) != rightStrand.charAt(i)) distance++;
        this.distance = distance;
    }

    public int getHammingDistance() {
        return distance;
    }
}
