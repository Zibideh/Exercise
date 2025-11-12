import java.util.Scanner;

public class Exsercice5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Entrez la taille de dumier (N) : ");
        int N = scanner.nextInt();

        for (int ligne = 0; ligne < N; ligne++) {
            for (int colonne = 0; colonne < N; colonne++) {
                System.out.print("#");
                if ((ligne + colonne) % 2 == 0) {
                } else {
                    System.out.println("-");

                }
                System.out.println(); //Soute de la ligne après chaque ligne
            }

        }
    }
}