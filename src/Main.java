public class Main {
    public static void main(String[] args) {
        int[] a = {2, 4, 6, 8, 1, 3, 5, 7};
        int sum = 0;

        for (int i = 1; i < a.length; i += 2) {
            sum += a[i];
        }
        System.out.println("Sum: " + sum);
    }
}