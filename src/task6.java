import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] s = new int[6];
        int passed = 0;

        for (int i = 0; i < s.length; i++) {
            int x;
            do {
                System.out.print("Enter score " + (i + 1) + " (0-100): ");
                x = sc.nextInt();
            } while (x < 0 || x > 100);
            s[i] = x;
        }

        for (int i = 0; i < s.length; i++) {
            if (s[i] >= 60) {
                passed++;
            }
        }
        System.out.println("Passed: " + passed);
    }
}