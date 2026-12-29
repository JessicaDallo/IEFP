import java.util.Scanner;

public class ExG {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int num, lenthDigit;
        boolean arms = false;

        num = read.nextInt();
        System.out.println("0");
        for(int i = 1; i <= num; i++){
            lenthDigit = qqtInt(i);
            arms = isArmstrong(i, lenthDigit);
            if(arms)
                System.out.println(i);
            arms = false;
        }
    }
    public static boolean isArmstrong(int num, int lenthDig){
        int sum = 0, dig, temp, tempSum;

        temp = num;
        while(temp > 0){
         dig = temp % 10;
         temp = temp / 10;
         tempSum = (int) Math.pow(dig, lenthDig);
         sum = sum + tempSum;
        }
        if (sum == num)
            return true;
        return false;
    }

    public static int qqtInt(int num){
        int i = 0, dig, sum = 0;

        while (num > 0){
            dig = num % 10;
            num = num / 10;
            i++;
        }
        return i;

    }
}
