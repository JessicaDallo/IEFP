import java.util.Scanner;

public class ExM {
    public static void main(String[] args) {
        int a = 0, b = 1, nextNumber;
        Scanner read = new Scanner(System.in);

        int num = read.nextInt();
        if (num <= 0)
            return;
        System.out.println("0");
        for (int i = 2; i <= num; i++){
            nextNumber = a + b;
            a = b;
            System.out.printf("%d\n", b);
            b = nextNumber;
        }
    }
}
