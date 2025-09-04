package zha;
import java.util.Scanner;

public class maxSubcolumn {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int K = scanner.nextInt();
        int[] nums = new int[K];
        for (int i = 0; i < K; i++) {
            nums[i] = scanner.nextInt();
        }

        Long maxSum = -1L; // 初始设为-1，以区分全负数的情况
        Long currentSum = 0L;
        int start = 0, end = K - 1;
        int tempStart = 0;

        for (int i = 0; i < K; i++) {
            currentSum += nums[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            } else if (currentSum < 0) {
                currentSum = 0L;
                tempStart = i + 1;
            }
        }

        if (maxSum < 0) {
            System.out.println(0 + " " + nums[0] + " " + nums[K - 1]);
        } else {
            System.out.println(maxSum + " " + nums[start] + " " + nums[end]);
        }
    }
}