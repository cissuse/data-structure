package zha;
import java.util.Scanner;

public class PolynomialDerivative {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextInt()) {
            int a = in.nextInt();
            int b = in.nextInt();
            if(b != 1 && b != 0) {
                a = a * b;
                b = b - 1;
                if(!in.hasNextInt()) {
                     System.out.print(a + " " + b);
                } else {
                    System.out.print(a + " " + b + " ");
                }
            } else if ( b == 1) {
                 if(!in.hasNextInt()) {
                     System.out.print(a);
                } else {
                     System.out.print(a + " ");
                }
            } else {
                if(!in.hasNextInt()) {
                     System.out.print(0);
                } else {
                    System.out.print(0 + " ");
                }
            }
        }
    }
}