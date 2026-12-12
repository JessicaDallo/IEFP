import java.util.Scanner;

public class ExI {
    public static void main(String[] args) {
        int prime, fat;
        boolean divided = false;

        //primo
        prime = 2;
        fat = 1;
        Scanner read = new Scanner(System.in);
        int num1 = read.nextInt();
        int num2 = read.nextInt();

        while (num1 != 1 || num2 != 1){
            if(num1 % prime != 0 && num2 % prime != 0)
                prime = findPrime(prime);
            if(num1 % prime == 0){
               num1 = num1 / prime;
               divided = true;
            }
            if (num2 % prime == 0){
                num2 = num2 / prime;
               divided = true;
            }
            if (divided) {
                fat = fat * prime;
                divided = false;
            }
        }
        System.out.println(fat);

    }
    public static int findPrime (int num){
        int div = 0, i;

        do {
            div = 0;
            num++;
            for (i = 1; i <= num; i++) {
                if (num % i == 0)
                    div++;
            }
        }while (div != 2);
        return (num);
    }
}