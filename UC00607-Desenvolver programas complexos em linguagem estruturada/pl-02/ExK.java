import java.util.Scanner;
//primos
public class ExK {
    public static void main(String[] args) {
        int imp, div, num;
        Scanner read = new Scanner(System.in);

        imp = read.nextInt();
        if (imp <= 0)
            return;
        num = 1;
        for (int i = 1; i <= imp; i++) {
            div = 0;
            for(int j = 1; j <= num; j++)
                if(num % j == 0)
                    div++;
            if(div == 2)
                System.out.printf("%d\n", num);
            num++;
        }
    }
}