import java.util.Scanner;

public class ExG {
    public static void main(String[] args) {
        int num, div;

        div = 0;
        Scanner read = new Scanner(System.in);
        num = read.nextInt();
        for (int i = 1; i <= num ; i++){
            if(num % i == 0) {
                System.out.println(i + " ");
                div++;
            }
        }
        System.out.println("("+ div + ")");
    }
}

