import java.util.Scanner;

public class ExH {
    public static void main(String[] args) {
        int num, div;

        div = 0;
        Scanner read = new Scanner(System.in);
        num = read.nextInt();
        for(int i = 1; i <= num; i++){
            if (num %i == 0)
                div++;
        }
        if(div == 2)
            System.out.println("prime");
        else
            System.out.println("not prime");
    }
}
