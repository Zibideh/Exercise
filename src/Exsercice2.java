import java.util.Scanner;

public class Exsercice2 {

    //Methode pour afficher les N premier nombre de Fibonacci
    public static void afficherFibonacci(int N) {
        int a = 0, b = 1;
        System.out.println("Suite de Fibonacci :");
        for (int i = 0; i < N; i++) {
            System.out.println(a + "");
            int suivant = a + b;
            a = b;
            b = suivant;
        }
        System.out.println(); // Soute de ligne à la fin
    }

    public static void main(String[]args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Combien de nombres de Fibonacci veux tu afficher? ");
            int N = scanner.nextInt();

            afficherFibonacci(N); //Appel de la methode



    }
}