import java.util.Scanner;

/**
 * Q07_SeasonJudge
 * 月(1〜12)を入力し、それに対応する季節を表示する。
 */
public class Q07_SeasonJudge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();

        if (month >= 3 && month <= 5) {
            System.out.println("春");
        } else if (month >= 6 && month <= 8) {
            System.out.println("夏");
        } else if (month >= 9 && month <= 11) {
            System.out.println("秋");
        } else if (month == 12 || month == 1 || month == 2) {
            System.out.println("冬");
        } else {
            System.out.println("無効な月");
        }
        sc.close();
    }
}
