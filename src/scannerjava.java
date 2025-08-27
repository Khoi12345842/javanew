import java.util.Scanner;

public class scannerjava {
    static void main() {
        // khởi tạo đối tương scanner

        Scanner sc = new Scanner(System.in);
        System.out.println("mời nhập vào : ");
        String nhap = sc.nextLine();
        System.out.println("tên là :"+ nhap);
        System.out.println("mời nhập số :");
        int i= sc .nextInt();
        System.out.println("số là :"+i);
    }

}
