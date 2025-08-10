import java.util.Scanner;

public class BasicArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 integers:");

        int n[] = new int[5];
        int sum = 0;
        double average = 0;
        for (int i = 0; i < 5; i++) {
            n[i] = sc.nextInt();
            sum += n[i];
            average = (sum / 5);
        }
        int max = n[1];
        int min = n[1];
        for (int i = 0; i < n.length; i++) {
            if (n[i] > max)
                max = n[i];
            if (n[i] < min)
                min = n[i];
        }
        System.out.println("Maximum:" + max);
        System.out.println("Minimum:" + min);
        System.out.println("Sum:" + sum);
        System.out.println("Average:" + average);
    }
}
