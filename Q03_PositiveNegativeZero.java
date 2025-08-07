import java.util.Scanner;

/**
 * Q03_PositiveNegativeZero
 * 入力された数が正、負、ゼロのどれかを判定して表示する。
 */
public class Q03_PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x > 0) {
            System.out.println("正の数");
        } else if (x < 0) {
            System.out.println("負の数");
        } else {
            System.out.println("ゼロ");
        }
        sc.close();
    }
}

