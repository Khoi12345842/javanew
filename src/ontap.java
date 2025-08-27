import java.util.Scanner;

public class ontap {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("nhập hệ số 1 :");
        double a = sc.nextDouble();
        System.out.println("nhập hệ số 2 :");
        double b = sc.nextDouble();
        System.out.println("nhập hệ số 3 :");
        double c = sc.nextDouble();
        double d = b * b - 4 * a * c;
        if (d < 0) {
            System.out.println("phương trình vô nghiệm");
        } else if (d == 0) {
            double x = -b / (2 * a);
            System.out.println("phương trình có nghiệm kép x1=x2=" + x);
        } else {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("phương trình có 2 nghiệm phân biệt x1=" + x1 + " và x2=" + x2);
        }

    }
}