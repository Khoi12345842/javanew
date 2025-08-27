import java.util.Scanner;

public class javafor {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập số bất kì :");
        int n = sc.nextInt();
        System.out.println(n);
        for (int i = n; i <20 ;i++ ) {
            System.out.println("bạn nhập số :" + i);

        }
    }
}
