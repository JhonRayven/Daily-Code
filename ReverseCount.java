import java.util.Scanner;

public class ReverseCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numbers[] = new int[10];
        int even = 0;
        int odds = 0;

        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
        }
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter number " + (i + 1) + " :" + numbers[i]);
        }
        System.out.println("Numbers in reverse order:");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
            if (numbers[i] % 2 == 0)
                ++even;
            else {
                ++odds;
            }

        }
        System.out.println("\n" + "Even:" + even);
        System.out.println("Odds:" + odds);
    }
}
