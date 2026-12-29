import java.util.Scanner;

public class Task {
/*--------------------------------------
BEGIN
DS: res, num, x INTEGER
    DO
        READ(num)
        IF( num > 0 ) THEN
             res <-- 1
             FOR (x <-- num TO 1 STEP -1) DO
                 res <-- res * x
             ENDFOR
             WRITE(“result:”, res)
        ENDIF
    WHILE (num <> 0)
END
---------------------------------------*/
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num;
        do {
            num = sc.nextInt();
            if (num > 0) {
                int res = 1;
                for (int x = num; x >= 1; x--) {
                    res = res * x;
                }
                System.out.println("result:" + res);
            }
        } while (num != 0);
    }
}