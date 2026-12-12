import java.util.Scanner;

public class ExE {
    public static void main(String[] args) {
        int num, dig, cont;
        double pot;
        pot = 0;
        dig = 0;
        num = 0;
        cont = -1;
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
                cont++;
                pot = pot + (dig * (Math.pow(8, cont)));
                num = num / 10;
            }
            dig = num;
            pot = pot + (dig * (Math.pow(8, ++cont)));
            System.out.printf("The result is: %d\n", (int)pot);
            pot = 0;
            cont = -1;
        }
        read.close();
    }
}
