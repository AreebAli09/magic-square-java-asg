import java.util.Scanner;
public class MagicSquare {

    public static void main(String[] args) {

        int a[][] = new int[3][3], f = 0, sum = 0, sumM = 0, sumC = 0, sumR = 0, i, j;
        Scanner sc = new Scanner(System.in);

        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print("Enter Number in Pocket [" + i + "] [" + j + "]");
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("The Matrix is....");
        for (i = 0; i < 3; i++) {

            for (j = 0; j < 3; j++) {
                System.out.print(a[i][j] + "");
            }
            System.out.println();
        }

        for (i = 0; i < 3; i++) {

            for (j = 0; j < 3; j++) {
                if (i == j) {
                    sum = sum + a[i][j];
                }
                if (i + j == 3 - 1) {
                    sumM = sumM + a[i][j];
                }
            }
        }

        if (sum != sumM) {
            f = 1;
        } else {
            for (i = 0; i < 3; i++) {
                sumC = 0;
                sumR = 0;
                for (j = 0; j < 3; j++) {
                    sumC = sumC + a[i][j];
                    sumR = sumR + a[j][i];
                }
                if (sumC != sumR) {
                    f = 1;
                } else if (sum != sumC) {
                    f = 1;
                }
            }
        }
        if (f == 0) {
            System.out.println("The Matrix is a Magic Square Matrix.");
        } else {
            System.out.println("The Matrix is NOT a Magic Square Matrix.");
        }
    }
}