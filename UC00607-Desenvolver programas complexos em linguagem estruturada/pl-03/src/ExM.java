import java.util.Scanner;

public class ExM {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int num, neg  = 0, pos = 0, qtt = 0, contUni = 0;
        boolean unique = false;

        num = read.nextInt();
        if(num == 0)
            return;
        while(num != 0) {
            qtt++;
            if (isNegative(num))
                neg++;
            else
                pos++;
            if (isUnique(num)) {
                System.out.println(num);
                contUni++;
            }
            num = read.nextInt();
        }
        printResult(neg, pos, qtt, contUni);
    }

    public static boolean isUnique(int num){
        int dig, temp, dig2;

        if (num < 0)
            num = num * -1;
        temp = num;
        while(num > 0){
            dig = num%10;
            num = num /10;
            temp = num;
            while(temp > 0){
                dig2 = temp % 10;
                if (dig == dig2)
                    return false;
                temp = temp/10;
            }
        }
        return true;
    }

    public static boolean isNegative(int num){
        boolean checker = false;

        if(num < 0)
            return true;
        else
            return false;
    }

    public static void printResult (int neg, int pos, int qtt, int contUni){
        double percentPos, percentNeg, percentUni;
        percentNeg = percentCont(neg, qtt);
        percentPos = percentCont(pos, qtt);
        percentUni = percentCont(contUni, qtt);
        System.out.printf("negatives: %.2f%%%n", percentNeg);
        System.out.printf("positives: %.2f%%%n", percentPos);
        System.out.printf("with unique digits: %.2f%%%n", percentUni);
    }

    public static double percentCont (int num, int total){
        double x;
        x = ((double)num / total) * 100;
        return x;
    }

}
