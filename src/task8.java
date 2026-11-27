public class task8 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        int[] b = {1, 8, 3, 9, 5, 0};
        int matches = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == b[i]) {
                matches++;
            }
        }
        System.out.println("Matches: " + matches);
    }
}