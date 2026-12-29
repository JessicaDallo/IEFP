import java.util.Scanner;

public class ExO {
    public static void main(String[] args) {
        int excludedIng, pizzaQuant, pizza, numIndication = 0;
        boolean indication = false;
        Scanner read = new Scanner(System.in);

        System.out.println("quais ingredientes ??");
        excludedIng = read.nextInt();
        System.out.println("quantas pizzas menu de hoje??");
        pizzaQuant = read.nextInt();

        for(int i = 0; i < pizzaQuant; i++){
            pizza = read.nextInt();
            indication = isGoodPizza(pizza, excludedIng);
            if (indication){
                numIndication++;
                System.out.printf("Suggestion #%d:%d" , numIndication,pizza);
            }
            System.out.println("next pizza");
        }
    }
    public static boolean isGoodPizza (int pizza, int excludedPizza){
        int dig;
        boolean repeated;

        repeated = false;
        if (excludedPizza != 0){
            while (excludedPizza > 0)
            {
                dig = excludedPizza % 10;
                repeated = verifyRepeated (dig, pizza);
                if(repeated)
                    return false;
                excludedPizza = excludedPizza / 10;
            }
        }
        else{
             repeated = verifyRepeated (excludedPizza, pizza);
             if(repeated)
                 return false;
        }
        return true;
    }
    public static boolean verifyRepeated (int dig, int pizza){
        int temp;

        while (pizza > 0){
            temp = pizza % 10;
            if (dig == temp)
                    return true;
            pizza = pizza / 10;
        }
        return false;
    }
}
