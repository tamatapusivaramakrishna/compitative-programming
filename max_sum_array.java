import java.util.Scanner;
public class max_sum_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int Sum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < n; i++) {
            Sum = Math.max(nums[i], Sum + nums[i]);
            maxSum = Math.max(maxSum, Sum);
        }
        System.out.println(maxSum);
    }
}