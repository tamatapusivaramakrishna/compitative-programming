import java.util.Scanner;
public class max_sum_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int Sum = arr[0];
        int maxSum = arr[0];
        for (int i = 1; i < n; i++) {
            Sum = Math.max(arr[i], Sum + arr[i]);
            maxSum = Math.max(maxSum, Sum);
        }
        System.out.println(maxSum);
    }
}