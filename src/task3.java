import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {5, 2, 8, 2, 7, 1, 9, 4};

        System.out.print("Enter value to find: ");
        int t = sc.nextInt();
        int p = -1;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == t) {
                p = i;
                break;
            }
        }

        if (p != -1) {
            System.out.println("Index: " + p);
        } else {
            System.out.println("Not found");
        }
    }
}