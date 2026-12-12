import java.util.Scanner;

public class ExF {
    public static void main(String[] args) {
        char dig1,dig2;
        boolean pal;

        Scanner read = new Scanner(System.in);
        String str = read.next();
        pal = true;
        int length = str.length();
        for(int i = 0; i < length; i++){
            dig1 = str.charAt(i);
            dig2 = str.charAt(length-(1+i));
            if (dig1 != dig2) {
                pal = false;
            }
        }
        if (pal){
            System.out.println("palindrome");
        }
        else
            System.out.println("not palindrome");

    }
}
