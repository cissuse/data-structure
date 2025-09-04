package zha;
import java.io.StreamTokenizer;
import java.util.HashSet;
import java.util.Scanner;

public class maxSubcolumn2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        StreamTokenizer s
        in.nextInt();
        int curSum = 0, maxSum = 0;
        int cur = 0, first = 0, last = 0, resFirst = 0;
        while (in.hasNextInt()) {
            cur = in.nextInt();
            if (curSum == 0) {
                first = cur;
            }
            curSum += cur;
            
            if (curSum > maxSum) {
                maxSum = curSum;
                last = cur;
                resFirst = first;
            } else if (curSum < 0) {
                curSum = 0;
            }
        }
        System.out.println(maxSum + " " + resFirst + " " + last);
    }
}