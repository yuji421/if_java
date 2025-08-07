import java.util.Scanner;

/**
 * Q01_EvenOrOdd
 * ユーザーから整数を受け取り、それが偶数か奇数かを表示する。
 */
public class Q01_EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("偶数です");
        } else {
            System.out.println("奇数です");
        }
        sc.close();
    }
}
