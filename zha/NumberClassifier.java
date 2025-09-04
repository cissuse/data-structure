package zha;
import java.util.Scanner;

public class NumberClassifier {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] res = new int[4];
        float state3 = 0F;
        int coutStage3 = 0;
        int flag1 = 0;
        for (int i = 0; i < n; i++) {
            int cur = in.nextInt();
            int ys = cur % 5;
            if (ys == 0 && cur % 2 == 0) {
                res[0] += cur;
            }
            if (ys == 1) {
                if (flag1 == 0) {
                    res[1] += cur;
                    flag1 = 1;
                } else {
                    res[1] -= cur;
                    flag1 = 0;
                }
            }
            if (ys == 2) {
                res[2] ++;
            }
            if (ys == 3) {
                state3 ++;
                coutStage3 ++;
            }
            if (ys == 4) {
                if (cur > res[3]) {
                    res[3] = cur;
                }
            }
        }
    }
}