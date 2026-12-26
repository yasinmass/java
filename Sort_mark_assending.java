
package array;

public class Sort_mark_assending {

    public static void main(String[] args) {

        int a1[] = {10, 30, 50, 20, 23};

        for (int i = 0; i < a1.length; i++) {

            for (int j = 0; j < a1.length - i - 1; j++) {

                if (a1[j] > a1[j + 1]) {

                    int temp = a1[j];
                    a1[j] = a1[j + 1];
                    a1[j + 1] = temp;

                }
            }
        }

        for (int k = 0; k < a1.length; k++) {
            System.out.print(a1[k] + " ");
        }
    }
}
