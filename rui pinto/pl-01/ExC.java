import java.util.Scanner;

public class ExC {
    public static void main(String[] args) {
        int multi, num, dig, flag;

        multi = 1;
        dig = 0;
        flag = 0;
        Scanner read = new Scanner(System.in);
        num = read.nextInt();
        while(num > 9){
            dig = num % 10;
            if (dig % 2 != 0){
                flag = 1;
                multi = multi * dig;
            }
            num = num / 10;
        }
        if (num % 2 != 0) {
            dig = num;
            multi = multi * dig;
            flag = 1;
        }
        if (flag == 0)
            System.out.println("no odd digits");
        else 
            System.out.printf("The result is: %d", multi);
        read.close();
    }
}