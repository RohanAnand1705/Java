public class Q5 {
    public static void main(String[] args) {

        int scoreRohan = 83;
        int scoreArun = 72;
        int scoreKavin = 79;

        if (scoreRohan >= scoreArun && scoreRohan >= scoreKavin) {
            System.out.println("Rohan has the highest score: " + scoreRohan);
        } 
        else if (scoreArun >= scoreRohan && scoreArun >= scoreKavin) {
            System.out.println("Arun has the highest score: " + scoreArun);
        } 
        else {
            System.out.println("Kavin has the highest score: " + scoreKavin);
        }
    }
}