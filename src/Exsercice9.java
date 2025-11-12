import java.util.Scanner;

public class Exsercice9 {
        // Méthode pour vérifier la divisibilité par 2, 3, 5 ou 7
        public static void verifierNombrePremier() {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Entrez un nombre entier : ");
            int N = scanner.nextInt();

            int diviseur = 2;
            boolean divisible = false;

            while (diviseur <= 7) {
                if (N != diviseur && N % diviseur == 0) {
                    divisible = true;
                    break;
                }
                diviseur++;
            }

            if (divisible) {
                System.out.println("Pas premier");
            } else {
                System.out.println("Peut-être premier");
            }
        }

        public static void main(String[] args) {
            verifierNombrePremier();
        }
    }