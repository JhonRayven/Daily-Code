import java.util.Scanner;

public class CountEvenOdds {
    public static void main(String[] args) {

        int numbers[] = { 1, 2, 3, 45, 5, 6 };
        int even = 0;
        int odds = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                even++;
            } else {
                odds++;
            }
        }
        System.out.println("Even:" + even);
        System.out.println("Odds:" + odds);
    }
}
