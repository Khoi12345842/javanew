import java.util.Scanner;

public class break_contineu {
    static void main() {
//        int tong=0;
//        for(int i=1;i<11;i++){
//            int daithuacuai=1;
//            int u=i;
//            while(u>0){
//                daithuacuai=daithuacuai*u;
//                u--;
//            }
//            tong=tong+daithuacuai;
//        }
//        for(int i=1;i<10000;i++)
//        {
//            int tong=0;
//            int u=i;
//            while (u>0)
//            {
//
//                if (i%u!=0)
//                {
//                    u--;
//                    continue;
//                }
//                tong=tong+u;
//                u--;
//
//
//            }
//            if(tong-i ==i)
//            {
//                System.out.println("số hoàn hảo là :"+i);
//            }
//        }

        Scanner sc = new Scanner(System.in);

        char c;

        do {
            System.out.println("nhập số cần kiểm tra :");
            int n = sc.nextInt();

            int tong = 0;
            int u = n - 1;
            while (u > 0) {

                if (n % u != 0) {
                    u--;
                    continue;
                }
                tong = tong + u;
                u--;
                if (tong==1)
                {
                    System.out.println("số nguyên tố");
                }
                else
                {
                    System.out.println("không phải số nguyên tố");
                }

            }
            System.out.println("nhập lựa chọn y/n :");
            c= sc.next().charAt(0);
        }
        while (c=='y' || c=='Y');
        System.out.println("bạn đã thoát chương trình");

    }

}