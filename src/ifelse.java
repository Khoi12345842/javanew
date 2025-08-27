import java.util.Scanner;

public class ifelse {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập số tuổi của bạn");
        int n = sc.nextInt();
        if (n<18)
        {
            System.out.println("bạn dưới 18 ");
        }
        else {
            System.out.println("bạn trên 18 ");
        }



    }

}
