import java.util.Scanner;

/**
 * Q06_MultipleCheck
 * 入力された数が3の倍数、5の倍数、またはその両方かを判定する。
 */
public class Q06_MultipleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 3 == 0 && n % 5 == 0) {
            System.out.println("3と5の倍数");
        } else if (n % 3 == 0) {
            System.out.println("3の倍数");
        } else if (n % 5 == 0) {
            System.out.println("5の倍数");
        } else {
            System.out.println("どちらでもない");
        }
        sc.close();
    }
}
