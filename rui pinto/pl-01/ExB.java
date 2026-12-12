import java.util.Scanner;

public class ExB {
    public static void main(String[] args) {
        int soma, num, dig;

        soma = 0;
        dig = 0;
        num = 0;
        Scanner read = new Scanner(System.in);
        while (num >= 0){
            num = read.nextInt();
            if (num < 0){
                System.out.print("\n");
                read.close();
                break;
            }
            while(num > 9){
                dig = num % 10;
                if (dig % 2 == 0)
                    soma = soma + dig;
                num = num / 10;
            }
            if (num % 2 == 0) {
                dig = num;
                soma = soma + dig;
            }
            System.out.printf("The sum of all even numbers is: %d\n", soma);
            soma = 0;
        }
    }
}