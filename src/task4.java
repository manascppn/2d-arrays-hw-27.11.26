import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {4, 12, 7, 20, 3, 15, 9};

        System.out.print("Enter limit: ");
        int limit = sc.nextInt();

        for (int i = 0; i < a.length; i++) {
            if (a[i] > limit) {
                a[i] = limit;
            }
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}