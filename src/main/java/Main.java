
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados

        Scanner sc = new Scanner(System.in);

        int CODIGO1, NUM1, CODIGO2, NUM2;

        double VALOR1, VALOR2, TOTAL;

        CODIGO1 = sc.nextInt();
        NUM1 = sc.nextInt();
        VALOR1 = sc.nextDouble();
        CODIGO2 = sc.nextInt();
        NUM2 = sc.nextInt();
        VALOR2 = sc.nextDouble();

        TOTAL = (NUM1 * VALOR1) + (NUM2 * VALOR2);

        System.out.printf("VALOR A PAGAR: R$ %.2f\n", TOTAL);

    }
}
