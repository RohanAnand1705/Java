public class Q4b {
    public static void main(String[] args) {

        int roll1 = 101;
        int roll2 = 202;

        System.out.println("Before Swapping:");
        System.out.println("Roll 1 = " + roll1);
        System.out.println("Roll 2 = " + roll2);

        roll1 = roll1 + roll2;
        roll2 = roll1 - roll2;
        roll1 = roll1 - roll2;

        System.out.println("After Swapping:");
        System.out.println("Roll 1 = " + roll1);
        System.out.println("Roll 2 = " + roll2);
    }
}