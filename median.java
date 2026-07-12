import java.util.Scanner;

public class median {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n1 = sc.nextInt();
            int n2 = sc.nextInt();
            int[] arr2 = new int[n2];
            int[] arr1 = new int[n1];
            for (int i = 0; i < n1; i++) {
                arr1[i] = sc.nextInt();
            }
            for (int i = 0; i < n2; i++) {
                arr2[i] = sc.nextInt();
            }
            int[] arr3 = new int[n1 + n2];
            System.arraycopy(arr1, 0, arr3, 0, n1);
            System.arraycopy(arr2, 0, arr3, n1, n2);

            int total = n1 + n2;
            int mid = total / 2;

            if (total % 2 == 0) {
                System.out.println((arr3[mid - 1] + arr3[mid]) / 2.0);
            } else {
                System.out.println(arr3[mid]);
            }
        }
    }
}