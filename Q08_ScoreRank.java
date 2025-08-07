import java.util.Scanner;

/**
 * Q08_ScoreRank
 * 得点を入力し、以下の基準でランクを表示する。
 * 90以上: S, 80以上: A, 70以上: B, 60以上: C, それ以下: F
 */
public class Q08_ScoreRank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score >= 90) {
            System.out.println("S");
        } else if (score >= 80) {
            System.out.println("A");
        } else if (score >= 70) {
            System.out.println("B");
        } else if (score >= 60) {
            System.out.println("C");
        } else {
            System.out.println("F");
        }
        sc.close();
    }
}
