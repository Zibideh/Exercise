import java.util.Random;
import java.util.Scanner;

public class Exsercice6 {

    // Méthode pour lancer le jeu
    public static void jouerDevineLeNombre() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int secret = random.nextInt(100) + 1; // nombre entre 1 et 100
        int essai;

        System.out.println("Devine le nombre entre 1 et 100 !");

        do {
            System.out.print("Ta proposition : ");
            essai = scanner.nextInt();

            if (essai < secret) {
                System.out.println("Trop petit !");
            } else if (essai > secret) {
                System.out.println("Trop grand !");
            } else {
                System.out.println("🎉 Bravo ! Tu as trouvé le nombre !");
            }
        } while (essai != secret);
    }

    public static void main(String[] args) {
        jouerDevineLeNombre(); // Appel de la méthode
    }
}
