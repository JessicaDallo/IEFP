import java.util.Scanner;

public class ExE {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int num, num2, bigger = 0, bigger2 = 0, checkDigits = 0, tempDigits, qqt;
        boolean checkBigger = false;
        qqt = read.nextInt();

        for (int i = 0; i < qqt; i++) {
            num = read.nextInt();
            num2 = read.nextInt();
            if (bigger == 0) {
                bigger = num;
                bigger2 = num2;
            }
            tempDigits = verifyDigits(num, num2);
            if (tempDigits >= checkDigits && tempDigits != 0) {
                checkDigits = tempDigits;
                checkBigger = verifyBigger(num, num2, bigger, bigger2);
                if (checkBigger){
                    bigger = num;
                    bigger2 = num2;
                }
            }
        }
        if(checkDigits == 0){
            System.out.println("no result");
        }
        else
            System.out.printf("%d/%d", bigger, bigger2);
    }

    public static int verifyDigits(int num, int num2){
        int dig, dig2, i = 0;
       // boolean checkDigits = false;

        while (num > 0 || num2 > 0){
            dig = num % 10;
            dig2 = num2 % 10;
            num = num / 10;
            num2 = num2 / 10;
            if (dig == dig2)
                i++;
        }
        return (i);

    }
    public static boolean verifyBigger(int num, int num2, int bigger, int bigger2){
        boolean resultNum = false,resultNum2 = false;
        if(bigger <= num)
            resultNum = true;
        if(bigger2 <= num2)
            resultNum2 = true;
        if(resultNum || resultNum2)
            return true;
        return false;
    }
}
