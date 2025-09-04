package zha;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PassingChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; i++) {
            String s = scanner.nextLine();
            if (isValid(s)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    private static boolean isValid(String s) {
        if (!s.matches("[PAT]+")) {
            return false;
        }
        Pattern pattern = Pattern.compile("^(A*)P(A+)T(A*)$");
        Matcher matcher = pattern.matcher(s);
        if (matcher.find()) {
            String a = matcher.group(1);
            String b = matcher.group(2);
            String c = matcher.group(3);
            int lenA = a.length();
            int lenB = b.length();
            int lenC = c.length();
            return lenA * lenB == lenC;
        }
        return false;
    }
}