package zha;
import java.util.Scanner;

public class PolynomialOperations {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PolyNode y1 = new PolyNode();
        PolyNode y2 = new PolyNode();
        readPolyNode(y1, in);
        readPolyNode(y2, in);

        printPolyNode(y1);
        printPolyNode(y2);
    }

    static void printPolyNode(PolyNode polyNode) {
        while (polyNode != null) {
            System.out.println(polyNode.coef + " " + polyNode.expon);
            polyNode = polyNode.next;
        }
    }

    static void readPolyNode(PolyNode polyNode, Scanner scanner) {
        int n = scanner.nextInt();
        PolyNode last = polyNode;
        while (n > 0) {
            PolyNode temp = new PolyNode(scanner.nextInt(), scanner.nextInt());
            last.next = temp;
            last = temp;
            n--;
        }
    }
}

class PolyNode {
    int coef;
    int expon;
    PolyNode next;

    public PolyNode(int coef, int expon) {
        this.coef = coef;
        this.expon = expon;
        this.next = null;
    }

    public PolyNode() {
    }
}