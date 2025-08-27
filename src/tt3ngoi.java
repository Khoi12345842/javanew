import java.sql.SQLOutput;
import java.util.Scanner;

public class tt3ngoi {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhâp số bất kì ");
        switch (sc.nextInt()) {
            case 1:
                System.out.println("bạn nhập số 1");
                break;
            case 2:
                System.out.println("bạn nhập số 2");
                break;
            case 3:
                System.out.println("bạn nhập số 3");
                break;
            default:
                System.out.println("bạn nhập số khác");
                break;
        }

    }

}

