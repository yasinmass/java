
package code_cheif;

import java.util.*;

public class Simple_statistics {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {

            int n = scanner.nextInt();
            int k = scanner.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            // Sort the array
            Arrays.sort(a);

            // Calculate sum of remaining elements
            double sum = 0;

            for (int i = k; i < n - k; i++) {
                sum += a[i];
            }

            // Calculate average
            double avg = sum / (n - 2 * k);

            System.out.println(avg);
        }

        scanner.close();
    }
}
