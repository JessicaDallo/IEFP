import java.util.Scanner;

public class ExN {
    public static void main(String[] args) {
        int number = 1, beforeDig, digit, beforeNumber;
        Scanner read = new Scanner(System.in);
        boolean biggerThanBefore =false, ascendingNumbers = false;

        number = read.nextInt();
        if (number < 0) {
            return;
        }
        do {
            beforeNumber = number;
            number = read.nextInt();
            if (number < 0)
                    break;
            biggerThanBefore = isBiggerThan(number, beforeNumber);
            ascendingNumbers = checkDigits(number);
            if (biggerThanBefore && ascendingNumbers)
                System.out.printf("%d\n", number);
            biggerThanBefore = false;
            ascendingNumbers = false;
        } while (number >= 0);
    }

    public static boolean isBiggerThan(int number, int beforeNumber){
        if (number > beforeNumber)
            return true;
        else
           return  false;
    }
    public static boolean checkDigits(int number) {
        int dig, aux, nextDigit;
        aux = number;
        while (aux > 9) {
            dig = aux % 10;
            aux = aux / 10;
            nextDigit = aux % 10;
            if (dig <= nextDigit) {
                return false;
            }
        }
        return true;
    }
}