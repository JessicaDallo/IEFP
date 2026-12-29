import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int age;
        double height;
        String firstName;
        String address;

        age = sc.nextInt();         // [1]
        height = sc.nextDouble();   // [2]
        firstName = sc.next();      // [3]
        sc.nextLine();              // [4]
        address = sc.nextLine();    // [5]

        System.out.print("various ways to output results using "); // [6]
        System.out.println("print(), println() and printf()");     // [7]
        System.out.printf("age=%d height=%.2f firstname=%s address=%s", age, height, firstName, address); // [8]
    }
}
