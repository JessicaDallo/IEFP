import java.util.Scanner;

public class ExP {
    public static void main(String[] args) {
        int number, dig, checker, aux, cont;
        Scanner read = new Scanner(System.in);

        do {
            number = read.nextInt();
            aux = number;
            cont = 1;
                if (number < 0)
                    return;
                while (aux > 9) {
                    dig = aux % 10;
                    aux = aux / 10;
                    checker = isRepeated(aux, dig, cont);
                    if (checker > cont) {
                        System.out.printf("%d : digit (%d) repeated in positions (%d) and (%d)\n", number, dig, cont, checker);
                        break;
                    }
                    cont++;
                }
        } while(true);
   }
   public static int isRepeated(int number, int dig, int cont){
       int temp, aux;

       aux = number;
       while (aux > 0) {
           temp = aux % 10;
           cont++;
           if (temp == dig)
               return cont;
           aux = aux / 10;
       }
       return 0;
   }
}
