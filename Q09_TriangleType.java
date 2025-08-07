import java.util.Scanner;

/**
 * Q09_TriangleType
 * 3辺の長さを入力し、正三角形・二等辺三角形・不等辺三角形のいずれかを表示する。
 */
public class Q09_TriangleType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a == b && b == c) {
            System.out.println("正三角形");
        } else if (a == b || b == c || a == c) {
            System.out.println("二等辺三角形");
        } else {
            System.out.println("不等辺三角形");
        }
        sc.close();
    }
}
