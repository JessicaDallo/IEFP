import java.util.Scanner;
//percentagem
public class ExJ {
    public static void main(String[] args) {
        int n, number, quantDig, quantDiv, dig;
        double percent, biggerPercent = 0;
        Scanner read = new Scanner(System.in);

        n = read.nextInt();
        if (n <= 0)
            return;
        for (int i = 0; i < n; i++) {
            quantDig = 0;
            quantDiv = 0;
            number = read.nextInt();
            int aux = number;
            while (aux > 9) {
                dig = aux % 10;
                if (dig != 0) {
                    if (number % dig == 0)
                        quantDiv++;
                }
                quantDig++;
                aux = aux / 10;
            }
            if (aux != 0) {
                if (number % aux == 0)
                    quantDiv++;
            }
            quantDig++;
            percent = ((double)quantDiv / quantDig) * 100;
            if(percent > biggerPercent)
                biggerPercent = percent;
            System.out.printf("%.2f%%%n", percent);
        }
        System.out.printf("(%.2f%%)\n", biggerPercent);
    }
}