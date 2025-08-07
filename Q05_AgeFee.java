import java.util.Scanner;

/**
 * Q05_AgeFee
 * 年齢を入力して、以下のように分類する:
 * 0-5歳: 無料, 6-12歳: 子供料金, 13-64歳: 大人料金, 65歳以上: シニア料金
 */
public class Q05_AgeFee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age >= 0 && age <= 5) {
            System.out.println("無料");
        } else if (age <= 12) {
            System.out.println("子供料金");
        } else if (age <= 64) {
            System.out.println("大人料金");
        } else {
            System.out.println("シニア料金");
        }
        sc.close();
    }
}
