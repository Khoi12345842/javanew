import java.util.Scanner;

public class whileloop {
    static void main() {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("nhập số bất kì :");
//        int n = sc.nextInt();
//        while (n != 0) {
//            System.out.println("bạn nhập số :" + n);
//            if(n>0)
//            {
//                n--;
//            }
//            else {
//                n++;
//            }
//        }
        //do while
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập số bất kì");
        int n = sc.nextInt();
        do {
            System.out.println("bạn nhập số :" + n);
            if (n > 0) {
                n--;
            } else {
                n++;
            }
        }
        while (n != 0);


    }
}
