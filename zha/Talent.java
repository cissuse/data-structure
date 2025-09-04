package zha;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Talent {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        int L = in.nextInt();
        int H = in.nextInt();
        // 记录
        List<Student> sList = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            Student curStudent = new Student(in.nextInt(), in.nextInt(), in.nextInt());
            sList.add(curStudent);
        }
        // 处理
        sList.stream().forEach((item) -> System.out.println(item.toString()));
        // 输出
    }
}

class Student implements Comparable<Student> {
    int stuCode;
    int dSource;
    int cSource;

    public Student(int stuCode, int dSource, int cSource) {
        this.stuCode = stuCode;
        this.dSource = dSource;
        this.cSource = cSource;
    }

    @Override
    public String toString() {
        return "Student [stuCode=" + stuCode + ", dSource=" + dSource + ", cSource=" + cSource + "]";
    }

    @Override
    public int compareTo(Student stu) {
        int res = Integer.compare(this.dSource, stu.dSource);
        if (res != 0) {
            return res;
        }
        return Integer.compare(this.cSource, stu.cSource);
    }
}