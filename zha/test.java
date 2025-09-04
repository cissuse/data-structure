package zha;
import java.util.Map;

public class test {
    public static void main(String[] args) {
        String s = "Hello, Bob! You are learning Java!";
        s.replaceAll("\\$\\{name\\}", "bolb");
        s.replaceAll("\\$\\{lang\\}", "java");
        System.out.println(s);
    }
    static public String template(String tpl, Map<String, String> values) {
        
    }
}
