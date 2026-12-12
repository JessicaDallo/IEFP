import java.util.Scanner;

public class ExZ {
    public static void main(String[] args) {
        double percent;
        int number, odd = 0, dig, even = 0, count= 0;
        Scanner read = new Scanner(System.in);

        number = read.nextInt();
        if(number < 0)
            return;
        while (number > 9){
            dig = number % 10;
            count++;
            if (dig % 2 == 0)
                even++;
            else {
                if (odd < dig)
                    odd = dig;
            }
            number = number / 10;
        }
        count++;
        if (number % 2 == 0)
            even++;
        else {
            if (odd < number)
                odd = number;
        }
        percent = ((double) even / count) * 100;
            System.out.printf("%.2f%%%n", percent);
        if(odd == 0)
            System.out.println("no odd digits");
        else
            System.out.printf("%d\n", odd);
    }
}
