import java.util.Scanner;

public class ExB {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int numberStud, numberDis;

        System.out.println("numeros de alunos: ");
        numberStud = read.nextInt();
        System.out.println("numero de disciplinas");
        numberDis = read.nextInt();
        String[] discipline = new String[numberDis];
        int[] approved = new int[numberDis];
        for(int i = 0; i < numberDis; i++){
            System.out.println("discipline: ");
            discipline[i] = read.next();
            System.out.println("Approved");
            approved[i] = read.nextInt();
        }
        printResults(discipline, numberStud, approved);
    }
    public static void printResults(String[] discipline, int numberStud, int[] approved){
        for (int i = 0; i < discipline.length; i++){
            System.out.println("Subject: " + discipline[i]);
            printStars("Approved: ", approved[i]);
            printStars("Failed: ", (numberStud - approved[i]));
        }
    }
    public static void printStars (String str, int stars){
        System.out.print(str);
        for(int i = 0; i < stars; i++ ){
            System.out.print("*");
        }
        System.out.println();
    }
}


