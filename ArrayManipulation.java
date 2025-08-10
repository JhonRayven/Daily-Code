import java.util.Scanner;

public class ArrayManipulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num[] = new int[10];
        int even, odds;

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter number " + (i + 1) + ":");
            num[i] = sc.nextInt();
        }
        System.out.print("\nOriginal array: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(num[i] + " ");
        }

        System.out.print("\nReversed array: ");
        for (int i = num.length - 1; i >= 0; i--) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
        System.out.print("\nEven: ");
        for (int i = 0; i < 10; i++) {
            if (num[i] % 2 == 0) {
                even = num[i];
                System.out.print(even + " ");
            }
        }

        System.out.print("\nOdds: ");
        for (int i = 0; i < 10; i++) {
            if (num[i] % 2 == 1) {
                odds = num[i];
                System.out.print(odds + " ");
            }
        }

    }
}
