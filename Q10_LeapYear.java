import java.util.Scanner;

/**
 * Q10_LeapYear
 * 西暦を入力し、その年が閏年かどうかを判定する。
 * 閏年の条件: 4で割り切れる年。ただし100で割り切れる年は除くが、400で割り切れる年は閏年。
 */
public class Q10_LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("閏年です");
        } else {
            System.out.println("平年です");
        }
        sc.close();
    }
}
