import java.util.Scanner;

/**
 * Q02_PassOrFail
 * ユーザーから点数を受け取り、60点以上なら合格、それ以外は不合格と表示する。
 */
public class Q02_PassOrFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();
        if (score >= 60) {
            System.out.println("合格");
        } else {
            System.out.println("不合格");
        }
        sc.close();
    }
}
