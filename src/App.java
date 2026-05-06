import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int[] arreglo = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

         Insertion ins = new Insertion();
         Shell sh = new Shell();

        while (true) {

            System.out.println("\n==== PROGRAMA ====");
            System.out.println("1. Ejecutar");
            System.out.println("2. Salir");

            int op = sc.nextInt();

            if (op == 2) break;

            System.out.print("Insercion ascendente? (true/false): ");
            boolean asc1 = sc.nextBoolean();

            System.out.print("Shell ascendente? (true/false): ");
            boolean asc2 = sc.nextBoolean();

            ins.sort(arreglo, asc1);
            sh.sort(arreglo, asc2);
        }

        sc.close();
    }
}
