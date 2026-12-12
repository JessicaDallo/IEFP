import java.util.Scanner;

public class ExA {
    public static void main(String[] args) {
        final int K = 5;
        double average = 0.00;
        int number, n, soma = 0;
        boolean isValid = false;
        Scanner read = new Scanner(System.in);

        n = read.nextInt();
        if (n < 0)
            return;
        for (int i = 0; i < K; i++){
            number = read.nextInt();
            isValid = checklen(n, number);
            if (isValid)
                soma = soma + number;
            else {
                if(soma != 0)
                    average = ((double)soma / i);
                break;
            }
        }
        System.out.printf("%.2f\n", average);
    }
    public static boolean checklen(int n, int number){
        int dig, i = 0;

        while (number > 0){
            dig = number % 10;
            number = number /10;
            i++;
        }
        if (i >= n)
            return false;
        else
            return true;
    }
}
