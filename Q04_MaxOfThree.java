import java.util.Scanner;

/**
 * Q04_MaxOfThree
 * 3つの整数を入力し、その中で最大の数を表示する。
 */
public class Q04_MaxOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("最大値: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("最大値: " + b);
        } else {
            System.out.println("最大値: " + c);
        }
        sc.close();
    }
}
